package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class jg0 extends t43 {
    public final pud b;

    public jg0(pud pudVar) {
        super((byte) 2);
        this.b = pudVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(ue3 ue3Var) {
        ig0[] ig0VarArr;
        if (ue3Var != null) {
            xvf b = xvf.b(ue3Var);
            Bitmap bitmap = (Bitmap) ue3Var.d;
            pud pudVar = this.b;
            if (bitmap != null) {
                if (!pudVar.k()) {
                    ig0VarArr = new ig0[0];
                } else {
                    try {
                        o08 o08Var = new o08(bitmap);
                        bof bofVar = (bof) pudVar.m();
                        raf.h(bofVar);
                        Parcel a = bofVar.a();
                        int i = i6e.a;
                        a.writeStrongBinder(o08Var);
                        i6e.a(a, b);
                        Parcel S = bofVar.S(a, 2);
                        ig0[] ig0VarArr2 = (ig0[]) S.createTypedArray(ig0.CREATOR);
                        S.recycle();
                        ig0VarArr = ig0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        ig0VarArr = new ig0[0];
                    }
                }
                if (ig0VarArr == null) {
                    vi6.i("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer u = ue3Var.u();
                raf.h(u);
                if (!pudVar.k()) {
                    ig0VarArr = new ig0[0];
                } else {
                    try {
                        o08 o08Var2 = new o08(u);
                        bof bofVar2 = (bof) pudVar.m();
                        raf.h(bofVar2);
                        Parcel a2 = bofVar2.a();
                        int i2 = i6e.a;
                        a2.writeStrongBinder(o08Var2);
                        i6e.a(a2, b);
                        Parcel S2 = bofVar2.S(a2, 1);
                        ig0[] ig0VarArr3 = (ig0[]) S2.createTypedArray(ig0.CREATOR);
                        S2.recycle();
                        ig0VarArr = ig0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        ig0VarArr = new ig0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(ig0VarArr.length);
            for (ig0 ig0Var : ig0VarArr) {
                sparseArray.append(ig0Var.b.hashCode(), ig0Var);
            }
            return sparseArray;
        }
        vi6.i("No frame supplied.");
        return null;
    }
}
