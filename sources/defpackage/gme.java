package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class gme extends ug0 {
    public final s3e q;

    public gme(s3e s3eVar, dcd dcdVar) {
        super(dk2.j, dcdVar);
        this.q = s3eVar;
    }

    @Override
    public final void n(s25 s25Var) {
        s3e s3eVar = this.q;
        fxe fxeVar = (fxe) s25Var;
        zre zreVar = new zre(this);
        try {
            yme ymeVar = s3eVar.r;
            int c = ymeVar.c();
            byte[] bArr = new byte[c];
            ree.b(ymeVar, bArr, c);
            s3eVar.b = bArr;
            off offVar = (off) fxeVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = qqd.a;
            obtain.writeStrongBinder(zreVar);
            obtain.writeInt(1);
            s3eVar.writeToParcel(obtain, 0);
            try {
                offVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
