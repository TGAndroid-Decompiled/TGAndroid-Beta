package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class jg0 extends x43 {
    public final drd b;

    public jg0(drd drdVar) {
        super((byte) 2);
        this.b = drdVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(lp3 lp3Var) {
        ig0[] ig0VarArr;
        if (lp3Var != null) {
            lsf b = lsf.b(lp3Var);
            Bitmap bitmap = (Bitmap) lp3Var.d;
            drd drdVar = this.b;
            if (bitmap != null) {
                if (!drdVar.k()) {
                    ig0VarArr = new ig0[0];
                } else {
                    try {
                        hz7 hz7Var = new hz7(bitmap);
                        pkf pkfVar = (pkf) drdVar.m();
                        j7f.h(pkfVar);
                        Parcel a = pkfVar.a();
                        int i = v2e.a;
                        a.writeStrongBinder(hz7Var);
                        v2e.a(a, b);
                        Parcel S = pkfVar.S(a, 2);
                        ig0[] ig0VarArr2 = (ig0[]) S.createTypedArray(ig0.CREATOR);
                        S.recycle();
                        ig0VarArr = ig0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        ig0VarArr = new ig0[0];
                    }
                }
                if (ig0VarArr == null) {
                    gi6.j("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer u = lp3Var.u();
                j7f.h(u);
                if (!drdVar.k()) {
                    ig0VarArr = new ig0[0];
                } else {
                    try {
                        hz7 hz7Var2 = new hz7(u);
                        pkf pkfVar2 = (pkf) drdVar.m();
                        j7f.h(pkfVar2);
                        Parcel a2 = pkfVar2.a();
                        int i2 = v2e.a;
                        a2.writeStrongBinder(hz7Var2);
                        v2e.a(a2, b);
                        Parcel S2 = pkfVar2.S(a2, 1);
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
        gi6.j("No frame supplied.");
        return null;
    }
}
