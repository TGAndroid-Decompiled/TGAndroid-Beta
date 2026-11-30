package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class af0 extends n23 {
    public final zid b;

    public af0(zid zidVar) {
        super((byte) 2);
        this.b = zidVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(zm3 zm3Var) {
        ze0[] ze0VarArr;
        if (zm3Var != null) {
            ikf b = ikf.b(zm3Var);
            Bitmap bitmap = (Bitmap) zm3Var.d;
            zid zidVar = this.b;
            if (bitmap != null) {
                if (!zidVar.k()) {
                    ze0VarArr = new ze0[0];
                } else {
                    try {
                        ws7 ws7Var = new ws7(bitmap);
                        ncf ncfVar = (ncf) zidVar.m();
                        vye.h(ncfVar);
                        Parcel a = ncfVar.a();
                        int i = rud.a;
                        a.writeStrongBinder(ws7Var);
                        rud.a(a, b);
                        Parcel S = ncfVar.S(a, 2);
                        ze0[] ze0VarArr2 = (ze0[]) S.createTypedArray(ze0.CREATOR);
                        S.recycle();
                        ze0VarArr = ze0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        ze0VarArr = new ze0[0];
                    }
                }
                if (ze0VarArr == null) {
                    kr5.i("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = zm3Var.v();
                vye.h(v);
                if (!zidVar.k()) {
                    ze0VarArr = new ze0[0];
                } else {
                    try {
                        ws7 ws7Var2 = new ws7(v);
                        ncf ncfVar2 = (ncf) zidVar.m();
                        vye.h(ncfVar2);
                        Parcel a2 = ncfVar2.a();
                        int i2 = rud.a;
                        a2.writeStrongBinder(ws7Var2);
                        rud.a(a2, b);
                        Parcel S2 = ncfVar2.S(a2, 1);
                        ze0[] ze0VarArr3 = (ze0[]) S2.createTypedArray(ze0.CREATOR);
                        S2.recycle();
                        ze0VarArr = ze0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        ze0VarArr = new ze0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(ze0VarArr.length);
            for (ze0 ze0Var : ze0VarArr) {
                sparseArray.append(ze0Var.b.hashCode(), ze0Var);
            }
            return sparseArray;
        }
        kr5.i("No frame supplied.");
        return null;
    }
}
