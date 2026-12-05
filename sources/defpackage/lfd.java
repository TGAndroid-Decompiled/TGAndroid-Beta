package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;
public final class lfd extends ufd {
    public final ih0 b;

    public lfd(int i, ih0 ih0Var) {
        super(i);
        this.b = ih0Var;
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
            this.b.o(new Status(10, wx6.p(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override
    public final void c(dkb dkbVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ih0 ih0Var = this.b;
        ((Map) dkbVar.b).put(ih0Var, valueOf);
        ih0Var.b(new kgd(dkbVar, ih0Var));
    }

    @Override
    public final void d(red redVar) {
        try {
            ih0 ih0Var = this.b;
            try {
                try {
                    ih0Var.n(redVar.b);
                } catch (DeadObjectException e) {
                    ih0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                ih0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
