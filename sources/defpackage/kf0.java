package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class kf0 extends i33 {
    public final uld b;

    public kf0(uld uldVar) {
        super((byte) 2);
        this.b = uldVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(vn3 vn3Var) {
        jf0[] jf0VarArr;
        if (vn3Var != null) {
            cnf b = cnf.b(vn3Var);
            Bitmap bitmap = (Bitmap) vn3Var.d;
            uld uldVar = this.b;
            if (bitmap != null) {
                if (!uldVar.k()) {
                    jf0VarArr = new jf0[0];
                } else {
                    try {
                        iv7 iv7Var = new iv7(bitmap);
                        hff hffVar = (hff) uldVar.m();
                        w1f.h(hffVar);
                        Parcel a = hffVar.a();
                        int i = nxd.a;
                        a.writeStrongBinder(iv7Var);
                        nxd.a(a, b);
                        Parcel S = hffVar.S(a, 2);
                        jf0[] jf0VarArr2 = (jf0[]) S.createTypedArray(jf0.CREATOR);
                        S.recycle();
                        jf0VarArr = jf0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        jf0VarArr = new jf0[0];
                    }
                }
                if (jf0VarArr == null) {
                    ue6.j("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer w = vn3Var.w();
                w1f.h(w);
                if (!uldVar.k()) {
                    jf0VarArr = new jf0[0];
                } else {
                    try {
                        iv7 iv7Var2 = new iv7(w);
                        hff hffVar2 = (hff) uldVar.m();
                        w1f.h(hffVar2);
                        Parcel a2 = hffVar2.a();
                        int i2 = nxd.a;
                        a2.writeStrongBinder(iv7Var2);
                        nxd.a(a2, b);
                        Parcel S2 = hffVar2.S(a2, 1);
                        jf0[] jf0VarArr3 = (jf0[]) S2.createTypedArray(jf0.CREATOR);
                        S2.recycle();
                        jf0VarArr = jf0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        jf0VarArr = new jf0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(jf0VarArr.length);
            for (jf0 jf0Var : jf0VarArr) {
                sparseArray.append(jf0Var.b.hashCode(), jf0Var);
            }
            return sparseArray;
        }
        ue6.j("No frame supplied.");
        return null;
    }
}
