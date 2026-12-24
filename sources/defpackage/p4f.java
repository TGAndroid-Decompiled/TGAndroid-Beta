package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class p4f extends fj0 {
    public final dme q;

    public p4f(dme dmeVar, rud rudVar) {
        super(rn2.j, rudVar);
        this.q = dmeVar;
    }

    @Override
    public final void n(yb5 yb5Var) {
        dme dmeVar = this.q;
        nff nffVar = (nff) yb5Var;
        iaf iafVar = new iaf(this);
        try {
            h5f h5fVar = dmeVar.r;
            int c = h5fVar.c();
            byte[] bArr = new byte[c];
            bxe.b(h5fVar, bArr, c);
            dmeVar.b = bArr;
            xxf xxfVar = (xxf) nffVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = b9e.a;
            obtain.writeStrongBinder(iafVar);
            obtain.writeInt(1);
            dmeVar.writeToParcel(obtain, 0);
            try {
                xxfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
