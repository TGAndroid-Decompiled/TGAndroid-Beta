package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;
public final class sld extends bmd {
    public final th0 b;

    public sld(int i, th0 th0Var) {
        super(i);
        this.b = th0Var;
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
            this.b.o(new Status(10, j47.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override
    public final void c(zob zobVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        th0 th0Var = this.b;
        ((Map) zobVar.b).put(th0Var, valueOf);
        th0Var.b(new qmd(zobVar, th0Var));
    }

    @Override
    public final void d(ykd ykdVar) {
        try {
            th0 th0Var = this.b;
            try {
                try {
                    th0Var.n(ykdVar.b);
                } catch (DeadObjectException e) {
                    th0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                th0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
