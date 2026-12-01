package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class kf0 extends i33 {
    public final vld b;

    public kf0(vld vldVar) {
        super((byte) 2);
        this.b = vldVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(un3 un3Var) {
        jf0[] jf0VarArr;
        if (un3Var != null) {
            dnf b = dnf.b(un3Var);
            Bitmap bitmap = (Bitmap) un3Var.d;
            vld vldVar = this.b;
            if (bitmap != null) {
                if (!vldVar.k()) {
                    jf0VarArr = new jf0[0];
                } else {
                    try {
                        jv7 jv7Var = new jv7(bitmap);
                        iff iffVar = (iff) vldVar.m();
                        x1f.h(iffVar);
                        Parcel a = iffVar.a();
                        int i = oxd.a;
                        a.writeStrongBinder(jv7Var);
                        oxd.a(a, b);
                        Parcel S = iffVar.S(a, 2);
                        jf0[] jf0VarArr2 = (jf0[]) S.createTypedArray(jf0.CREATOR);
                        S.recycle();
                        jf0VarArr = jf0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        jf0VarArr = new jf0[0];
                    }
                }
                if (jf0VarArr == null) {
                    te6.i("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer w = un3Var.w();
                x1f.h(w);
                if (!vldVar.k()) {
                    jf0VarArr = new jf0[0];
                } else {
                    try {
                        jv7 jv7Var2 = new jv7(w);
                        iff iffVar2 = (iff) vldVar.m();
                        x1f.h(iffVar2);
                        Parcel a2 = iffVar2.a();
                        int i2 = oxd.a;
                        a2.writeStrongBinder(jv7Var2);
                        oxd.a(a2, b);
                        Parcel S2 = iffVar2.S(a2, 1);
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
        te6.i("No frame supplied.");
        return null;
    }
}
