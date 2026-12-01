package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class fdd extends mcd {
    public final bpb b;
    public final TaskCompletionSource c;
    public final mof d;

    public fdd(int i, bpb bpbVar, TaskCompletionSource taskCompletionSource, mof mofVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = bpbVar;
        this.d = mofVar;
        if (i == 2 && bpbVar.b) {
            te6.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = rwd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = i3e.a(i2);
                    }
                    a = new f40(str);
                    break;
                } else {
                    if (str == null) {
                        str = i3e.a(i2);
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
    public final void c(qob qobVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) qobVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new xhb(qobVar, taskCompletionSource));
    }

    @Override
    public final void d(ecd ecdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(ecdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(hdd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final ga4[] f(ecd ecdVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(ecd ecdVar) {
        return this.b.b;
    }

    @Override
    public final int h(ecd ecdVar) {
        return this.b.c;
    }
}
