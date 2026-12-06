package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;
public final class rfd extends agd {
    public final mh0 b;

    public rfd(int i, mh0 mh0Var) {
        super(i);
        this.b = mh0Var;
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
            this.b.o(new Status(10, ez6.o(simpleName, ": ", localizedMessage, new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length())), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override
    public final void c(bec becVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        mh0 mh0Var = this.b;
        ((Map) becVar.b).put(mh0Var, valueOf);
        mh0Var.b(new pgd(becVar, mh0Var));
    }

    @Override
    public final void d(xed xedVar) {
        try {
            mh0 mh0Var = this.b;
            try {
                try {
                    mh0Var.n(xedVar.b);
                } catch (DeadObjectException e) {
                    mh0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                mh0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }
}
