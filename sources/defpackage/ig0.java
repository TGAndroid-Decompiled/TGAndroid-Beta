package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class ig0 extends m43 {
    public final ipd b;

    public ig0(ipd ipdVar) {
        super((byte) 2);
        this.b = ipdVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(xo3 xo3Var) {
        hg0[] hg0VarArr;
        if (xo3Var != null) {
            qqf b = qqf.b(xo3Var);
            Bitmap bitmap = (Bitmap) xo3Var.d;
            ipd ipdVar = this.b;
            if (bitmap != null) {
                if (!ipdVar.k()) {
                    hg0VarArr = new hg0[0];
                } else {
                    try {
                        uy7 uy7Var = new uy7(bitmap);
                        vif vifVar = (vif) ipdVar.m();
                        o5f.h(vifVar);
                        Parcel a = vifVar.a();
                        int i = a1e.a;
                        a.writeStrongBinder(uy7Var);
                        a1e.a(a, b);
                        Parcel S = vifVar.S(a, 2);
                        hg0[] hg0VarArr2 = (hg0[]) S.createTypedArray(hg0.CREATOR);
                        S.recycle();
                        hg0VarArr = hg0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        hg0VarArr = new hg0[0];
                    }
                }
                if (hg0VarArr == null) {
                    jh6.j("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = xo3Var.v();
                o5f.h(v);
                if (!ipdVar.k()) {
                    hg0VarArr = new hg0[0];
                } else {
                    try {
                        uy7 uy7Var2 = new uy7(v);
                        vif vifVar2 = (vif) ipdVar.m();
                        o5f.h(vifVar2);
                        Parcel a2 = vifVar2.a();
                        int i2 = a1e.a;
                        a2.writeStrongBinder(uy7Var2);
                        a1e.a(a2, b);
                        Parcel S2 = vifVar2.S(a2, 1);
                        hg0[] hg0VarArr3 = (hg0[]) S2.createTypedArray(hg0.CREATOR);
                        S2.recycle();
                        hg0VarArr = hg0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        hg0VarArr = new hg0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(hg0VarArr.length);
            for (hg0 hg0Var : hg0VarArr) {
                sparseArray.append(hg0Var.b.hashCode(), hg0Var);
            }
            return sparseArray;
        }
        jh6.j("No frame supplied.");
        return null;
    }
}
