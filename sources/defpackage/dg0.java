package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class dg0 extends g43 {
    public final pod b;

    public dg0(pod podVar) {
        super((byte) 2);
        this.b = podVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(uo3 uo3Var) {
        cg0[] cg0VarArr;
        if (uo3Var != null) {
            xpf b = xpf.b(uo3Var);
            Bitmap bitmap = (Bitmap) uo3Var.d;
            pod podVar = this.b;
            if (bitmap != null) {
                if (!podVar.k()) {
                    cg0VarArr = new cg0[0];
                } else {
                    try {
                        px7 px7Var = new px7(bitmap);
                        cif cifVar = (cif) podVar.m();
                        r4f.h(cifVar);
                        Parcel a = cifVar.a();
                        int i = h0e.a;
                        a.writeStrongBinder(px7Var);
                        h0e.a(a, b);
                        Parcel S = cifVar.S(a, 2);
                        cg0[] cg0VarArr2 = (cg0[]) S.createTypedArray(cg0.CREATOR);
                        S.recycle();
                        cg0VarArr = cg0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        cg0VarArr = new cg0[0];
                    }
                }
                if (cg0VarArr == null) {
                    eg6.i("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = uo3Var.v();
                r4f.h(v);
                if (!podVar.k()) {
                    cg0VarArr = new cg0[0];
                } else {
                    try {
                        px7 px7Var2 = new px7(v);
                        cif cifVar2 = (cif) podVar.m();
                        r4f.h(cifVar2);
                        Parcel a2 = cifVar2.a();
                        int i2 = h0e.a;
                        a2.writeStrongBinder(px7Var2);
                        h0e.a(a2, b);
                        Parcel S2 = cifVar2.S(a2, 1);
                        cg0[] cg0VarArr3 = (cg0[]) S2.createTypedArray(cg0.CREATOR);
                        S2.recycle();
                        cg0VarArr = cg0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        cg0VarArr = new cg0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(cg0VarArr.length);
            for (cg0 cg0Var : cg0VarArr) {
                sparseArray.append(cg0Var.b.hashCode(), cg0Var);
            }
            return sparseArray;
        }
        eg6.i("No frame supplied.");
        return null;
    }
}
