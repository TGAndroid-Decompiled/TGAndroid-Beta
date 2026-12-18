package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class ug0 extends b63 {
    public final p1e b;

    public ug0(p1e p1eVar) {
        super((byte) 2);
        this.b = p1eVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(re3 re3Var) {
        tg0[] tg0VarArr;
        if (re3Var != null) {
            v2g b = v2g.b(re3Var);
            Bitmap bitmap = (Bitmap) re3Var.d;
            p1e p1eVar = this.b;
            if (bitmap != null) {
                if (!p1eVar.k()) {
                    tg0VarArr = new tg0[0];
                } else {
                    try {
                        l58 l58Var = new l58(bitmap);
                        avf avfVar = (avf) p1eVar.m();
                        mif.h(avfVar);
                        Parcel a = avfVar.a();
                        int i = ede.a;
                        a.writeStrongBinder(l58Var);
                        ede.a(a, b);
                        Parcel S = avfVar.S(a, 2);
                        tg0[] tg0VarArr2 = (tg0[]) S.createTypedArray(tg0.CREATOR);
                        S.recycle();
                        tg0VarArr = tg0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        tg0VarArr = new tg0[0];
                    }
                }
                if (tg0VarArr == null) {
                    nn6.k("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer t = re3Var.t();
                mif.h(t);
                if (!p1eVar.k()) {
                    tg0VarArr = new tg0[0];
                } else {
                    try {
                        l58 l58Var2 = new l58(t);
                        avf avfVar2 = (avf) p1eVar.m();
                        mif.h(avfVar2);
                        Parcel a2 = avfVar2.a();
                        int i2 = ede.a;
                        a2.writeStrongBinder(l58Var2);
                        ede.a(a2, b);
                        Parcel S2 = avfVar2.S(a2, 1);
                        tg0[] tg0VarArr3 = (tg0[]) S2.createTypedArray(tg0.CREATOR);
                        S2.recycle();
                        tg0VarArr = tg0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        tg0VarArr = new tg0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(tg0VarArr.length);
            for (tg0 tg0Var : tg0VarArr) {
                sparseArray.append(tg0Var.b.hashCode(), tg0Var);
            }
            return sparseArray;
        }
        nn6.k("No frame supplied.");
        return null;
    }
}
