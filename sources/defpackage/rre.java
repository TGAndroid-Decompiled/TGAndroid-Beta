package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class rre extends th0 {
    public final d9e q;

    public rre(d9e d9eVar, nhd nhdVar) {
        super(ll2.j, nhdVar);
        this.q = d9eVar;
    }

    @Override
    public final void n(y55 y55Var) {
        d9e d9eVar = this.q;
        p2f p2fVar = (p2f) y55Var;
        kxe kxeVar = new kxe(this);
        try {
            jse jseVar = d9eVar.r;
            int c = jseVar.c();
            byte[] bArr = new byte[c];
            cke.b(jseVar, bArr, c);
            d9eVar.b = bArr;
            zkf zkfVar = (zkf) p2fVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = bwd.a;
            obtain.writeStrongBinder(kxeVar);
            obtain.writeInt(1);
            d9eVar.writeToParcel(obtain, 0);
            try {
                zkfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
