package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class oje extends jg0 {
    public final z0e q;

    public oje(z0e z0eVar, l9d l9dVar) {
        super(jj2.j, l9dVar);
        this.q = z0eVar;
    }

    @Override
    public final void n(a15 a15Var) {
        z0e z0eVar = this.q;
        nue nueVar = (nue) a15Var;
        ipe ipeVar = new ipe(this);
        try {
            hke hkeVar = z0eVar.r;
            int c = hkeVar.c();
            byte[] bArr = new byte[c];
            ybe.b(hkeVar, bArr, c);
            z0eVar.b = bArr;
            xcf xcfVar = (xcf) nueVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = ynd.a;
            obtain.writeStrongBinder(ipeVar);
            obtain.writeInt(1);
            z0eVar.writeToParcel(obtain, 0);
            try {
                xcfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
