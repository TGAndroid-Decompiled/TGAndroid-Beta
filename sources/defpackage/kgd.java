package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class kgd extends rfd {
    public final fsb b;
    public final TaskCompletionSource c;
    public final rrf d;

    public kgd(int i, fsb fsbVar, TaskCompletionSource taskCompletionSource, rrf rrfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = fsbVar;
        this.d = rrfVar;
        if (i == 2 && fsbVar.b) {
            ih6.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = wzd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = o6e.a(i2);
                    }
                    a = new d50(str);
                    break;
                } else {
                    if (str == null) {
                        str = o6e.a(i2);
                    }
                    a = new d50(str);
                    break;
                }
        }
        this.c.trySetException(a);
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override
    public final void c(qec qecVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) qecVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new sxa(qecVar, taskCompletionSource));
    }

    @Override
    public final void d(jfd jfdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(jfdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(mgd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final hb4[] f(jfd jfdVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(jfd jfdVar) {
        return this.b.b;
    }

    @Override
    public final int h(jfd jfdVar) {
        return this.b.c;
    }
}
