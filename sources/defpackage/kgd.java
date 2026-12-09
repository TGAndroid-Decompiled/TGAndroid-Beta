package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;
public final class kgd extends tgd {
    public final sh0 b;

    public kgd(int i, sh0 sh0Var) {
        super(i);
        this.b = sh0Var;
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
            this.b.o(new Status(10, j07.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override
    public final void c(vec vecVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        sh0 sh0Var = this.b;
        ((Map) vecVar.b).put(sh0Var, valueOf);
        sh0Var.b(new jhd(vecVar, sh0Var));
    }

    @Override
    public final void d(qfd qfdVar) {
        try {
            sh0 sh0Var = this.b;
            try {
                try {
                    sh0Var.n(qfdVar.b);
                } catch (DeadObjectException e) {
                    sh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                sh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
