package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class kf0 extends i33 {
    public final rld b;

    public kf0(rld rldVar) {
        super((byte) 2);
        this.b = rldVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(un3 un3Var) {
        jf0[] jf0VarArr;
        if (un3Var != null) {
            zmf b = zmf.b(un3Var);
            Bitmap bitmap = (Bitmap) un3Var.d;
            rld rldVar = this.b;
            if (bitmap != null) {
                if (!rldVar.k()) {
                    jf0VarArr = new jf0[0];
                } else {
                    try {
                        fv7 fv7Var = new fv7(bitmap);
                        eff effVar = (eff) rldVar.m();
                        t1f.h(effVar);
                        Parcel a = effVar.a();
                        int i = kxd.a;
                        a.writeStrongBinder(fv7Var);
                        kxd.a(a, b);
                        Parcel S = effVar.S(a, 2);
                        jf0[] jf0VarArr2 = (jf0[]) S.createTypedArray(jf0.CREATOR);
                        S.recycle();
                        jf0VarArr = jf0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        jf0VarArr = new jf0[0];
                    }
                }
                if (jf0VarArr == null) {
                    te6.j("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer w = un3Var.w();
                t1f.h(w);
                if (!rldVar.k()) {
                    jf0VarArr = new jf0[0];
                } else {
                    try {
                        fv7 fv7Var2 = new fv7(w);
                        eff effVar2 = (eff) rldVar.m();
                        t1f.h(effVar2);
                        Parcel a2 = effVar2.a();
                        int i2 = kxd.a;
                        a2.writeStrongBinder(fv7Var2);
                        kxd.a(a2, b);
                        Parcel S2 = effVar2.S(a2, 1);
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
        te6.j("No frame supplied.");
        return null;
    }
}
