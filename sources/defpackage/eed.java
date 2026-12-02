package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class eed extends ldd {
    public final upb b;
    public final TaskCompletionSource c;
    public final mpf d;

    public eed(int i, upb upbVar, TaskCompletionSource taskCompletionSource, mpf mpfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = upbVar;
        this.d = mpfVar;
        if (i == 2 && upbVar.b) {
            of6.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = rxd.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = i4e.a(i2);
                    }
                    a = new s40(str);
                    break;
                } else {
                    if (str == null) {
                        str = i4e.a(i2);
                    }
                    a = new s40(str);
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
    public final void c(qib qibVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) qibVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new jpb(qibVar, taskCompletionSource));
    }

    @Override
    public final void d(ddd dddVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(dddVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(ged.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final bb4[] f(ddd dddVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(ddd dddVar) {
        return this.b.b;
    }

    @Override
    public final int h(ddd dddVar) {
        return this.b.c;
    }
}
