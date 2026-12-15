package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class hre extends th0 {
    public final t8e q;

    public hre(t8e t8eVar, ehd ehdVar) {
        super(ll2.j, ehdVar);
        this.q = t8eVar;
    }

    @Override
    public final void n(w55 w55Var) {
        t8e t8eVar = this.q;
        f2f f2fVar = (f2f) w55Var;
        axe axeVar = new axe(this);
        try {
            zre zreVar = t8eVar.r;
            int c = zreVar.c();
            byte[] bArr = new byte[c];
            sje.b(zreVar, bArr, c);
            t8eVar.b = bArr;
            pkf pkfVar = (pkf) f2fVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = rvd.a;
            obtain.writeStrongBinder(axeVar);
            obtain.writeInt(1);
            t8eVar.writeToParcel(obtain, 0);
            try {
                pkfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
