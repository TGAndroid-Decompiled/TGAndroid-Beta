package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class vre extends th0 {
    public final h9e q;

    public vre(h9e h9eVar, rhd rhdVar) {
        super(ll2.j, rhdVar);
        this.q = h9eVar;
    }

    @Override
    public final void n(b65 b65Var) {
        h9e h9eVar = this.q;
        t2f t2fVar = (t2f) b65Var;
        oxe oxeVar = new oxe(this);
        try {
            nse nseVar = h9eVar.r;
            int c = nseVar.c();
            byte[] bArr = new byte[c];
            gke.b(nseVar, bArr, c);
            h9eVar.b = bArr;
            dlf dlfVar = (dlf) t2fVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = fwd.a;
            obtain.writeStrongBinder(oxeVar);
            obtain.writeInt(1);
            h9eVar.writeToParcel(obtain, 0);
            try {
                dlfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
