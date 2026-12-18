package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;
public final class vsd extends etd {
    public final fi0 b;

    public vsd(int i, fi0 fi0Var) {
        super(i);
        this.b = fi0Var;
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
            this.b.o(new Status(10, ny6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override
    public final void c(iga igaVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        fi0 fi0Var = this.b;
        ((Map) igaVar.b).put(fi0Var, valueOf);
        fi0Var.b(new vtd(igaVar, fi0Var));
    }

    @Override
    public final void d(bsd bsdVar) {
        try {
            fi0 fi0Var = this.b;
            try {
                try {
                    fi0Var.n(bsdVar.b);
                } catch (DeadObjectException e) {
                    fi0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                fi0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
