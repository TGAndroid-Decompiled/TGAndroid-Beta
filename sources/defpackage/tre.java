package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class tre extends th0 {
    public final f9e q;

    public tre(f9e f9eVar, phd phdVar) {
        super(ll2.j, phdVar);
        this.q = f9eVar;
    }

    @Override
    public final void n(z55 z55Var) {
        f9e f9eVar = this.q;
        r2f r2fVar = (r2f) z55Var;
        mxe mxeVar = new mxe(this);
        try {
            lse lseVar = f9eVar.r;
            int c = lseVar.c();
            byte[] bArr = new byte[c];
            eke.b(lseVar, bArr, c);
            f9eVar.b = bArr;
            blf blfVar = (blf) r2fVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = dwd.a;
            obtain.writeStrongBinder(mxeVar);
            obtain.writeInt(1);
            f9eVar.writeToParcel(obtain, 0);
            try {
                blfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
