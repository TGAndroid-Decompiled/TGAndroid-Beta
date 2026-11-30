package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class hle extends jg0 {
    public final s2e q;

    public hle(s2e s2eVar, dbd dbdVar) {
        super(kj2.j, dbdVar);
        this.q = s2eVar;
    }

    @Override
    public final void n(v15 v15Var) {
        s2e s2eVar = this.q;
        gwe gweVar = (gwe) v15Var;
        are areVar = new are(this);
        try {
            zle zleVar = s2eVar.r;
            int c = zleVar.c();
            byte[] bArr = new byte[c];
            sde.b(zleVar, bArr, c);
            s2eVar.b = bArr;
            pef pefVar = (pef) gweVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = qpd.a;
            obtain.writeStrongBinder(areVar);
            obtain.writeInt(1);
            s2eVar.writeToParcel(obtain, 0);
            try {
                pefVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
