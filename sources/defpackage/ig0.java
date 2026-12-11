package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class ig0 extends k43 {
    public final bpd b;

    public ig0(bpd bpdVar) {
        super((byte) 2);
        this.b = bpdVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(wo3 wo3Var) {
        hg0[] hg0VarArr;
        if (wo3Var != null) {
            iqf b = iqf.b(wo3Var);
            Bitmap bitmap = (Bitmap) wo3Var.d;
            bpd bpdVar = this.b;
            if (bitmap != null) {
                if (!bpdVar.k()) {
                    hg0VarArr = new hg0[0];
                } else {
                    try {
                        hy7 hy7Var = new hy7(bitmap);
                        nif nifVar = (nif) bpdVar.m();
                        f5f.h(nifVar);
                        Parcel a = nifVar.a();
                        int i = t0e.a;
                        a.writeStrongBinder(hy7Var);
                        t0e.a(a, b);
                        Parcel S = nifVar.S(a, 2);
                        hg0[] hg0VarArr2 = (hg0[]) S.createTypedArray(hg0.CREATOR);
                        S.recycle();
                        hg0VarArr = hg0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        hg0VarArr = new hg0[0];
                    }
                }
                if (hg0VarArr == null) {
                    ih6.i("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = wo3Var.v();
                f5f.h(v);
                if (!bpdVar.k()) {
                    hg0VarArr = new hg0[0];
                } else {
                    try {
                        hy7 hy7Var2 = new hy7(v);
                        nif nifVar2 = (nif) bpdVar.m();
                        f5f.h(nifVar2);
                        Parcel a2 = nifVar2.a();
                        int i2 = t0e.a;
                        a2.writeStrongBinder(hy7Var2);
                        t0e.a(a2, b);
                        Parcel S2 = nifVar2.S(a2, 1);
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
        ih6.i("No frame supplied.");
        return null;
    }
}
