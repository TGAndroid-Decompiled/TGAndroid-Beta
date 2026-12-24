package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class dve extends th0 {
    public final pce q;

    public dve(pce pceVar, bld bldVar) {
        super(ll2.j, bldVar);
        this.q = pceVar;
    }

    @Override
    public final void n(k65 k65Var) {
        pce pceVar = this.q;
        c6f c6fVar = (c6f) k65Var;
        w0f w0fVar = new w0f(this);
        try {
            vve vveVar = pceVar.r;
            int c = vveVar.c();
            byte[] bArr = new byte[c];
            pne.b(vveVar, bArr, c);
            pceVar.b = bArr;
            mof mofVar = (mof) c6fVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = pzd.a;
            obtain.writeStrongBinder(w0fVar);
            obtain.writeInt(1);
            pceVar.writeToParcel(obtain, 0);
            try {
                mofVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
