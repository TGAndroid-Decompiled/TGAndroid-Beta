package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class bcd extends ibd {
    public final unb b;
    public final TaskCompletionSource c;
    public final jnf d;

    public bcd(int i, unb unbVar, TaskCompletionSource taskCompletionSource, jnf jnfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = unbVar;
        this.d = jnfVar;
        if (i == 2 && unbVar.b) {
            wd6.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = nvd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = n1e.a(i2);
                    }
                    a = new v30(str);
                    break;
                } else {
                    if (str == null) {
                        str = n1e.a(i2);
                    }
                    a = new v30(str);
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
    public final void c(ylc ylcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) ylcVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new gbb(ylcVar, taskCompletionSource));
    }

    @Override
    public final void d(abd abdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(abdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(dcd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final l94[] f(abd abdVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(abd abdVar) {
        return this.b.b;
    }

    @Override
    public final int h(abd abdVar) {
        return this.b.c;
    }
}
