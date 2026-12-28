package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class f5g extends m4g {
    public final yee b;
    public final TaskCompletionSource c;
    public final kl2 d;

    public f5g(int i, yee yeeVar, TaskCompletionSource taskCompletionSource, kl2 kl2Var) {
        super(i);
        this.c = taskCompletionSource;
        this.b = yeeVar;
        this.d = kl2Var;
        if (i == 2 && yeeVar.b) {
            ji6.l("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 14:
                a = bpg.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = bch.a(i2);
                    }
                    a = new y50(str);
                    break;
                } else {
                    if (str == null) {
                        str = bch.a(i2);
                    }
                    a = new y50(str);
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
    public final void c(cj9 cj9Var, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) cj9Var.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new ck9(cj9Var, taskCompletionSource));
    }

    @Override
    public final void d(e4g e4gVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(e4gVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(h5g.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final sc4[] f(e4g e4gVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(e4g e4gVar) {
        return this.b.b;
    }

    @Override
    public final int h(e4g e4gVar) {
        return this.b.c;
    }
}
