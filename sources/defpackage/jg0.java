package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class jg0 extends x43 {
    public final tqd b;

    public jg0(tqd tqdVar) {
        super((byte) 2);
        this.b = tqdVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(jp3 jp3Var) {
        ig0[] ig0VarArr;
        if (jp3Var != null) {
            bsf b = bsf.b(jp3Var);
            Bitmap bitmap = (Bitmap) jp3Var.d;
            tqd tqdVar = this.b;
            if (bitmap != null) {
                if (!tqdVar.k()) {
                    ig0VarArr = new ig0[0];
                } else {
                    try {
                        ez7 ez7Var = new ez7(bitmap);
                        fkf fkfVar = (fkf) tqdVar.m();
                        z6f.h(fkfVar);
                        Parcel a = fkfVar.a();
                        int i = l2e.a;
                        a.writeStrongBinder(ez7Var);
                        l2e.a(a, b);
                        Parcel S = fkfVar.S(a, 2);
                        ig0[] ig0VarArr2 = (ig0[]) S.createTypedArray(ig0.CREATOR);
                        S.recycle();
                        ig0VarArr = ig0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        ig0VarArr = new ig0[0];
                    }
                }
                if (ig0VarArr == null) {
                    ei6.j("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer u = jp3Var.u();
                z6f.h(u);
                if (!tqdVar.k()) {
                    ig0VarArr = new ig0[0];
                } else {
                    try {
                        ez7 ez7Var2 = new ez7(u);
                        fkf fkfVar2 = (fkf) tqdVar.m();
                        z6f.h(fkfVar2);
                        Parcel a2 = fkfVar2.a();
                        int i2 = l2e.a;
                        a2.writeStrongBinder(ez7Var2);
                        l2e.a(a2, b);
                        Parcel S2 = fkfVar2.S(a2, 1);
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
        ei6.j("No frame supplied.");
        return null;
    }
}
