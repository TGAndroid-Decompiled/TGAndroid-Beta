package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class tg0 extends m23 {
    public final bpg b;

    public tg0(bpg bpgVar) {
        super((byte) 2);
        this.b = bpgVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(oh2 oh2Var) {
        sg0[] sg0VarArr;
        if (oh2Var != null) {
            aqi b = aqi.b(oh2Var);
            Bitmap bitmap = (Bitmap) oh2Var.d;
            bpg bpgVar = this.b;
            if (bitmap != null) {
                if (!bpgVar.k()) {
                    sg0VarArr = new sg0[0];
                } else {
                    try {
                        nw7 nw7Var = new nw7(bitmap);
                        hii hiiVar = (hii) bpgVar.m();
                        z6i.h(hiiVar);
                        Parcel a = hiiVar.a();
                        int i = q0h.a;
                        a.writeStrongBinder(nw7Var);
                        q0h.a(a, b);
                        Parcel S = hiiVar.S(a, 2);
                        sg0[] sg0VarArr2 = (sg0[]) S.createTypedArray(sg0.CREATOR);
                        S.recycle();
                        sg0VarArr = sg0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        sg0VarArr = new sg0[0];
                    }
                }
                if (sg0VarArr == null) {
                    qf6.j("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = oh2Var.v();
                z6i.h(v);
                if (!bpgVar.k()) {
                    sg0VarArr = new sg0[0];
                } else {
                    try {
                        nw7 nw7Var2 = new nw7(v);
                        hii hiiVar2 = (hii) bpgVar.m();
                        z6i.h(hiiVar2);
                        Parcel a2 = hiiVar2.a();
                        int i2 = q0h.a;
                        a2.writeStrongBinder(nw7Var2);
                        q0h.a(a2, b);
                        Parcel S2 = hiiVar2.S(a2, 1);
                        sg0[] sg0VarArr3 = (sg0[]) S2.createTypedArray(sg0.CREATOR);
                        S2.recycle();
                        sg0VarArr = sg0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        sg0VarArr = new sg0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(sg0VarArr.length);
            for (sg0 sg0Var : sg0VarArr) {
                sparseArray.append(sg0Var.b.hashCode(), sg0Var);
            }
            return sparseArray;
        }
        qf6.j("No frame supplied.");
        return null;
    }
}
