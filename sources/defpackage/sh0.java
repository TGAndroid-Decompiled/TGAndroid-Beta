package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class sh0 extends x63 {
    public final knf b;

    public sh0(knf knfVar) {
        super((byte) 2);
        this.b = knfVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(t63 t63Var) {
        rh0[] rh0VarArr;
        if (t63Var != null) {
            noh b = noh.b(t63Var);
            Bitmap bitmap = (Bitmap) t63Var.d;
            knf knfVar = this.b;
            if (bitmap != null) {
                if (!knfVar.k()) {
                    rh0VarArr = new rh0[0];
                } else {
                    try {
                        v68 v68Var = new v68(bitmap);
                        tgh tghVar = (tgh) knfVar.m();
                        g4h.h(tghVar);
                        Parcel a = tghVar.a();
                        int i = bzf.a;
                        a.writeStrongBinder(v68Var);
                        bzf.a(a, b);
                        Parcel S = tghVar.S(a, 2);
                        rh0[] rh0VarArr2 = (rh0[]) S.createTypedArray(rh0.CREATOR);
                        S.recycle();
                        rh0VarArr = rh0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        rh0VarArr = new rh0[0];
                    }
                }
                if (rh0VarArr == null) {
                    po6.j("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer r = t63Var.r();
                g4h.h(r);
                if (!knfVar.k()) {
                    rh0VarArr = new rh0[0];
                } else {
                    try {
                        v68 v68Var2 = new v68(r);
                        tgh tghVar2 = (tgh) knfVar.m();
                        g4h.h(tghVar2);
                        Parcel a2 = tghVar2.a();
                        int i2 = bzf.a;
                        a2.writeStrongBinder(v68Var2);
                        bzf.a(a2, b);
                        Parcel S2 = tghVar2.S(a2, 1);
                        rh0[] rh0VarArr3 = (rh0[]) S2.createTypedArray(rh0.CREATOR);
                        S2.recycle();
                        rh0VarArr = rh0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        rh0VarArr = new rh0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(rh0VarArr.length);
            for (rh0 rh0Var : rh0VarArr) {
                sparseArray.append(rh0Var.b.hashCode(), rh0Var);
            }
            return sparseArray;
        }
        po6.j("No frame supplied.");
        return null;
    }
}
