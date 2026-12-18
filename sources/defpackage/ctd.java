package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class ctd extends jsd {
    public final f2c b;
    public final TaskCompletionSource c;
    public final vjb d;

    public ctd(int i, f2c f2cVar, TaskCompletionSource taskCompletionSource, vjb vjbVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = f2cVar;
        this.d = vjbVar;
        if (i == 2 && f2cVar.b) {
            nn6.k("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        this.c.trySetException(this.d.d(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override
    public final void c(iga igaVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) igaVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new hsa(igaVar, taskCompletionSource));
    }

    @Override
    public final void d(bsd bsdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(bsdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(etd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final lf4[] f(bsd bsdVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(bsd bsdVar) {
        return this.b.b;
    }

    @Override
    public final int h(bsd bsdVar) {
        return this.b.c;
    }
}
