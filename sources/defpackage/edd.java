package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class edd extends lcd {
    public final apb b;
    public final TaskCompletionSource c;
    public final lof d;

    public edd(int i, apb apbVar, TaskCompletionSource taskCompletionSource, lof lofVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = apbVar;
        this.d = lofVar;
        if (i == 2 && apbVar.b) {
            ue6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = qwd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = h3e.a(i2);
                    }
                    a = new f40(str);
                    break;
                } else {
                    if (str == null) {
                        str = h3e.a(i2);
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
    public final void c(pob pobVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) pobVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new whb(pobVar, taskCompletionSource));
    }

    @Override
    public final void d(dcd dcdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(dcdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(gdd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final ha4[] f(dcd dcdVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(dcd dcdVar) {
        return this.b.b;
    }

    @Override
    public final int h(dcd dcdVar) {
        return this.b.c;
    }
}
