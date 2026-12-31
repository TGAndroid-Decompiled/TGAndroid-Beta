package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class qgg extends wfg {
    public final xqe b;
    public final TaskCompletionSource c;
    public final yj2 d;

    public qgg(int i, xqe xqeVar, TaskCompletionSource taskCompletionSource, yj2 yj2Var) {
        super(i);
        this.c = taskCompletionSource;
        this.b = xqeVar;
        this.d = yj2Var;
        if (i == 2 && xqeVar.b) {
            qf6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 14:
                a = j0h.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = loh.a(i2);
                    }
                    a = new t50(str);
                    break;
                } else {
                    if (str == null) {
                        str = loh.a(i2);
                    }
                    a = new t50(str);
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
    public final void c(k49 k49Var, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) k49Var.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new xc9(k49Var, taskCompletionSource));
    }

    @Override
    public final void d(ofg ofgVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(ofgVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(sgg.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final sa4[] f(ofg ofgVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(ofg ofgVar) {
        return this.b.b;
    }

    @Override
    public final int h(ofg ofgVar) {
        return this.b.c;
    }
}
