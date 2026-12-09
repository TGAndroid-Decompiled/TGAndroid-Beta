package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class rgd extends yfd {
    public final jsb b;
    public final TaskCompletionSource c;
    public final zrf d;

    public rgd(int i, jsb jsbVar, TaskCompletionSource taskCompletionSource, zrf zrfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = jsbVar;
        this.d = zrfVar;
        if (i == 2 && jsbVar.b) {
            jh6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = d0e.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = v6e.a(i2);
                    }
                    a = new d50(str);
                    break;
                } else {
                    if (str == null) {
                        str = v6e.a(i2);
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
    public final void c(vec vecVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) vecVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new yxa(vecVar, taskCompletionSource));
    }

    @Override
    public final void d(qfd qfdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(qfdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(tgd.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final ib4[] f(qfd qfdVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(qfd qfdVar) {
        return this.b.b;
    }

    @Override
    public final int h(qfd qfdVar) {
        return this.b.c;
    }
}
