package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class pvd extends wud {
    public final g4c b;
    public final TaskCompletionSource c;
    public final tlb d;

    public pvd(int i, g4c g4cVar, TaskCompletionSource taskCompletionSource, tlb tlbVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = g4cVar;
        this.d = tlbVar;
        if (i == 2 && g4cVar.b) {
            wo6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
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
    public final void c(s8b s8bVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) s8bVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new e6b(s8bVar, taskCompletionSource));
    }

    @Override
    public final void d(oud oudVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(oudVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(rvd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final pg4[] f(oud oudVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(oud oudVar) {
        return this.b.b;
    }

    @Override
    public final int h(oud oudVar) {
        return this.b.c;
    }
}
