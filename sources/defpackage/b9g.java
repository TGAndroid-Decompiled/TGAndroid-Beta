package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
public abstract class b9g {
    public final byte a;

    public b9g(int i) {
        this.a = i;
    }

    public static Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract void a(Status status);

    public abstract void b(RuntimeException runtimeException);

    public abstract void c(uk9 uk9Var, boolean z);

    public abstract void d(y7g y7gVar);
}
