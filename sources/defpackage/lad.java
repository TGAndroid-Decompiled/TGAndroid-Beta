package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
public abstract class lad {
    public final byte a;

    public lad(int i) {
        this.a = i;
    }

    public static Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract void a(Status status);

    public abstract void b(RuntimeException runtimeException);

    public abstract void c(qkc qkcVar, boolean z);

    public abstract void d(i9d i9dVar);
}
