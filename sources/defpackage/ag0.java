package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class ag0 extends k33 {
    public final ljd b;

    public ag0(ljd ljdVar) {
        super((byte) 2);
        this.b = ljdVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(wn3 wn3Var) {
        zf0[] zf0VarArr;
        if (wn3Var != null) {
            ukf b = ukf.b(wn3Var);
            Bitmap bitmap = (Bitmap) wn3Var.d;
            ljd ljdVar = this.b;
            if (bitmap != null) {
                if (!ljdVar.k()) {
                    zf0VarArr = new zf0[0];
                } else {
                    try {
                        gt7 gt7Var = new gt7(bitmap);
                        zcf zcfVar = (zcf) ljdVar.m();
                        hze.h(zcfVar);
                        Parcel a = zcfVar.a();
                        int i = evd.a;
                        a.writeStrongBinder(gt7Var);
                        evd.a(a, b);
                        Parcel S = zcfVar.S(a, 2);
                        zf0[] zf0VarArr2 = (zf0[]) S.createTypedArray(zf0.CREATOR);
                        S.recycle();
                        zf0VarArr = zf0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        zf0VarArr = new zf0[0];
                    }
                }
                if (zf0VarArr == null) {
                    no5.i("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = wn3Var.v();
                hze.h(v);
                if (!ljdVar.k()) {
                    zf0VarArr = new zf0[0];
                } else {
                    try {
                        gt7 gt7Var2 = new gt7(v);
                        zcf zcfVar2 = (zcf) ljdVar.m();
                        hze.h(zcfVar2);
                        Parcel a2 = zcfVar2.a();
                        int i2 = evd.a;
                        a2.writeStrongBinder(gt7Var2);
                        evd.a(a2, b);
                        Parcel S2 = zcfVar2.S(a2, 1);
                        zf0[] zf0VarArr3 = (zf0[]) S2.createTypedArray(zf0.CREATOR);
                        S2.recycle();
                        zf0VarArr = zf0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        zf0VarArr = new zf0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(zf0VarArr.length);
            for (zf0 zf0Var : zf0VarArr) {
                sparseArray.append(zf0Var.b.hashCode(), zf0Var);
            }
            return sparseArray;
        }
        no5.i("No frame supplied.");
        return null;
    }
}
