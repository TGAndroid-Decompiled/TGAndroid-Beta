package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class vh0 extends f73 {
    public final d4e b;

    public vh0(d4e d4eVar) {
        super((byte) 2);
        this.b = d4eVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(b73 b73Var) {
        uh0[] uh0VarArr;
        if (b73Var != null) {
            h5g b = h5g.b(b73Var);
            Bitmap bitmap = (Bitmap) b73Var.d;
            d4e d4eVar = this.b;
            if (bitmap != null) {
                if (!d4eVar.k()) {
                    uh0VarArr = new uh0[0];
                } else {
                    try {
                        a78 a78Var = new a78(bitmap);
                        nxf nxfVar = (nxf) d4eVar.m();
                        zkf.h(nxfVar);
                        Parcel a = nxfVar.a();
                        int i = vfe.a;
                        a.writeStrongBinder(a78Var);
                        vfe.a(a, b);
                        Parcel S = nxfVar.S(a, 2);
                        uh0[] uh0VarArr2 = (uh0[]) S.createTypedArray(uh0.CREATOR);
                        S.recycle();
                        uh0VarArr = uh0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        uh0VarArr = new uh0[0];
                    }
                }
                if (uh0VarArr == null) {
                    wo6.j("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer r = b73Var.r();
                zkf.h(r);
                if (!d4eVar.k()) {
                    uh0VarArr = new uh0[0];
                } else {
                    try {
                        a78 a78Var2 = new a78(r);
                        nxf nxfVar2 = (nxf) d4eVar.m();
                        zkf.h(nxfVar2);
                        Parcel a2 = nxfVar2.a();
                        int i2 = vfe.a;
                        a2.writeStrongBinder(a78Var2);
                        vfe.a(a2, b);
                        Parcel S2 = nxfVar2.S(a2, 1);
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
        wo6.j("No frame supplied.");
        return null;
    }
}
