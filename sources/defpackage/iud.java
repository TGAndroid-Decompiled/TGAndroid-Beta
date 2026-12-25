package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
public abstract class iud {
    public final byte a;

    public iud(int i) {
        this.a = i;
    }

    public static Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract void a(Status status);

    public abstract void b(RuntimeException runtimeException);

    public abstract void c(t7b t7bVar, boolean z);

    public abstract void d(ftd ftdVar);
}
