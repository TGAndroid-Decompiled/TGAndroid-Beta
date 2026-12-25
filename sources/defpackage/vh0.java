package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class vh0 extends d73 {
    public final u2e b;

    public vh0(u2e u2eVar) {
        super((byte) 2);
        this.b = u2eVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(z63 z63Var) {
        uh0[] uh0VarArr;
        if (z63Var != null) {
            y3g b = y3g.b(z63Var);
            Bitmap bitmap = (Bitmap) z63Var.d;
            u2e u2eVar = this.b;
            if (bitmap != null) {
                if (!u2eVar.k()) {
                    uh0VarArr = new uh0[0];
                } else {
                    try {
                        m68 m68Var = new m68(bitmap);
                        ewf ewfVar = (ewf) u2eVar.m();
                        rjf.h(ewfVar);
                        Parcel a = ewfVar.a();
                        int i = mee.a;
                        a.writeStrongBinder(m68Var);
                        mee.a(a, b);
                        Parcel S = ewfVar.S(a, 2);
                        uh0[] uh0VarArr2 = (uh0[]) S.createTypedArray(uh0.CREATOR);
                        S.recycle();
                        uh0VarArr = uh0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        uh0VarArr = new uh0[0];
                    }
                }
                if (uh0VarArr == null) {
                    to6.k("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer r = z63Var.r();
                rjf.h(r);
                if (!u2eVar.k()) {
                    uh0VarArr = new uh0[0];
                } else {
                    try {
                        m68 m68Var2 = new m68(r);
                        ewf ewfVar2 = (ewf) u2eVar.m();
                        rjf.h(ewfVar2);
                        Parcel a2 = ewfVar2.a();
                        int i2 = mee.a;
                        a2.writeStrongBinder(m68Var2);
                        mee.a(a2, b);
                        Parcel S2 = ewfVar2.S(a2, 1);
                        uh0[] uh0VarArr3 = (uh0[]) S2.createTypedArray(uh0.CREATOR);
                        S2.recycle();
                        uh0VarArr = uh0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        uh0VarArr = new uh0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(uh0VarArr.length);
            for (uh0 uh0Var : uh0VarArr) {
                sparseArray.append(uh0Var.b.hashCode(), uh0Var);
            }
            return sparseArray;
        }
        to6.k("No frame supplied.");
        return null;
    }
}
