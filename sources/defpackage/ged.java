package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
public abstract class ged {
    public final byte a;

    public ged(int i) {
        this.a = i;
    }

    public static Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract void a(Status status);

    public abstract void b(RuntimeException runtimeException);

    public abstract void c(qib qibVar, boolean z);

    public abstract void d(ddd dddVar);
}
