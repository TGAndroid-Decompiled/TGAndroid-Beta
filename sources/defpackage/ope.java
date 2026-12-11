package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class ope extends th0 {
    public final b7e q;

    public ope(b7e b7eVar, mfd mfdVar) {
        super(zk2.j, mfdVar);
        this.q = b7eVar;
    }

    @Override
    public final void n(h55 h55Var) {
        b7e b7eVar = this.q;
        m0f m0fVar = (m0f) h55Var;
        hve hveVar = new hve(this);
        try {
            gqe gqeVar = b7eVar.r;
            int c = gqeVar.c();
            byte[] bArr = new byte[c];
            aie.b(gqeVar, bArr, c);
            b7eVar.b = bArr;
            xif xifVar = (xif) m0fVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = aud.a;
            obtain.writeStrongBinder(hveVar);
            obtain.writeInt(1);
            b7eVar.writeToParcel(obtain, 0);
            try {
                xifVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
