package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class vad extends cad {
    public final ymb b;
    public final TaskCompletionSource c;
    public final dmf d;

    public vad(int i, ymb ymbVar, TaskCompletionSource taskCompletionSource, dmf dmfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = ymbVar;
        this.d = dmfVar;
        if (i == 2 && ymbVar.b) {
            no5.i("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = gud.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = d0e.a(i2);
                    }
                    a = new v40(str);
                    break;
                } else {
                    if (str == null) {
                        str = d0e.a(i2);
                    }
                    a = new v40(str);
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
    public final void c(nmb nmbVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) nmbVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new ufb(nmbVar, taskCompletionSource));
    }

    @Override
    public final void d(u9d u9dVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(u9dVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(xad.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final da4[] f(u9d u9dVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(u9d u9dVar) {
        return this.b.b;
    }

    @Override
    public final int h(u9d u9dVar) {
        return this.b.c;
    }
}
