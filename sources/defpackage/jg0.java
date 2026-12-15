package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class jg0 extends x43 {
    public final hrd b;

    public jg0(hrd hrdVar) {
        super((byte) 2);
        this.b = hrdVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(lp3 lp3Var) {
        ig0[] ig0VarArr;
        if (lp3Var != null) {
            psf b = psf.b(lp3Var);
            Bitmap bitmap = (Bitmap) lp3Var.d;
            hrd hrdVar = this.b;
            if (bitmap != null) {
                if (!hrdVar.k()) {
                    ig0VarArr = new ig0[0];
                } else {
                    try {
                        kz7 kz7Var = new kz7(bitmap);
                        tkf tkfVar = (tkf) hrdVar.m();
                        n7f.h(tkfVar);
                        Parcel a = tkfVar.a();
                        int i = z2e.a;
                        a.writeStrongBinder(kz7Var);
                        z2e.a(a, b);
                        Parcel S = tkfVar.S(a, 2);
                        ig0[] ig0VarArr2 = (ig0[]) S.createTypedArray(ig0.CREATOR);
                        S.recycle();
                        ig0VarArr = ig0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        ig0VarArr = new ig0[0];
                    }
                }
                if (ig0VarArr == null) {
                    ji6.j("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer u = lp3Var.u();
                n7f.h(u);
                if (!hrdVar.k()) {
                    ig0VarArr = new ig0[0];
                } else {
                    try {
                        kz7 kz7Var2 = new kz7(u);
                        tkf tkfVar2 = (tkf) hrdVar.m();
                        n7f.h(tkfVar2);
                        Parcel a2 = tkfVar2.a();
                        int i2 = z2e.a;
                        a2.writeStrongBinder(kz7Var2);
                        z2e.a(a2, b);
                        Parcel S2 = tkfVar2.S(a2, 1);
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
        ji6.j("No frame supplied.");
        return null;
    }
}
