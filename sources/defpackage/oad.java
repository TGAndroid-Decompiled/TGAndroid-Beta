package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;
public final class oad extends xad {
    public final kh0 b;

    public oad(int i, kh0 kh0Var) {
        super(i);
        this.b = kh0Var;
    }

    @Override
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.b.o(new Status(10, ow6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override
    public final void c(nmb nmbVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        kh0 kh0Var = this.b;
        ((Map) nmbVar.b).put(kh0Var, valueOf);
        kh0Var.b(new mbd(nmbVar, kh0Var));
    }

    @Override
    public final void d(u9d u9dVar) {
        try {
            kh0 kh0Var = this.b;
            try {
                try {
                    kh0Var.n(u9dVar.b);
                } catch (DeadObjectException e) {
                    kh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                kh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
