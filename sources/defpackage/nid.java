package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class nid extends uhd {
    public final bub b;
    public final TaskCompletionSource c;
    public final wtf d;

    public nid(int i, bub bubVar, TaskCompletionSource taskCompletionSource, wtf wtfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = bubVar;
        this.d = wtfVar;
        if (i == 2 && bubVar.b) {
            hi6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = b2e.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = k9e.a(i2);
                    }
                    a = new e50(str);
                    break;
                } else {
                    if (str == null) {
                        str = k9e.a(i2);
                    }
                    a = new e50(str);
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
    public final void c(sgc sgcVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) sgcVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new fza(sgcVar, taskCompletionSource));
    }

    @Override
    public final void d(mhd mhdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(mhdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(pid.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final yb4[] f(mhd mhdVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(mhd mhdVar) {
        return this.b.b;
    }

    @Override
    public final int h(mhd mhdVar) {
        return this.b.c;
    }
}
