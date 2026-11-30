package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;
public final class cad extends lad {
    public final jg0 b;

    public cad(int i, jg0 jg0Var) {
        super(i);
        this.b = jg0Var;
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
            this.b.o(new Status(10, uv6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override
    public final void c(qkc qkcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        jg0 jg0Var = this.b;
        ((Map) qkcVar.b).put(jg0Var, valueOf);
        jg0Var.b(new abd(qkcVar, jg0Var));
    }

    @Override
    public final void d(i9d i9dVar) {
        try {
            jg0 jg0Var = this.b;
            try {
                try {
                    jg0Var.n(i9dVar.b);
                } catch (DeadObjectException e) {
                    jg0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                jg0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
