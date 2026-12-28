package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
public abstract class h5g {
    public final byte a;

    public h5g(int i) {
        this.a = i;
    }

    public static Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract void a(Status status);

    public abstract void b(RuntimeException runtimeException);

    public abstract void c(cj9 cj9Var, boolean z);

    public abstract void d(e4g e4gVar);
}
