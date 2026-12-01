package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class bdd extends icd {
    public final xob b;
    public final TaskCompletionSource c;
    public final iof d;

    public bdd(int i, xob xobVar, TaskCompletionSource taskCompletionSource, iof iofVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = xobVar;
        this.d = iofVar;
        if (i == 2 && xobVar.b) {
            te6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = nwd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = e3e.a(i2);
                    }
                    a = new f40(str);
                    break;
                } else {
                    if (str == null) {
                        str = e3e.a(i2);
                    }
                    a = new f40(str);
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
    public final void c(mob mobVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) mobVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new thb(mobVar, taskCompletionSource));
    }

    @Override
    public final void d(acd acdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(acdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(ddd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final ga4[] f(acd acdVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(acd acdVar) {
        return this.b.b;
    }

    @Override
    public final int h(acd acdVar) {
        return this.b.c;
    }
}
