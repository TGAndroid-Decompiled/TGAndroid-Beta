package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
public final class cid extends jhd {
    public final rtb b;
    public final TaskCompletionSource c;
    public final ktf d;

    public cid(int i, rtb rtbVar, TaskCompletionSource taskCompletionSource, ktf ktfVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = rtbVar;
        this.d = ktfVar;
        if (i == 2 && rtbVar.b) {
            ei6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override
    public final void a(Status status) {
        Exception a;
        switch (this.d.a) {
            case 13:
                a = p1e.a(status);
                break;
            default:
                int i = status.a;
                int i2 = status.a;
                String str = status.b;
                if (i == 8) {
                    if (str == null) {
                        str = y8e.a(i2);
                    }
                    a = new e50(str);
                    break;
                } else {
                    if (str == null) {
                        str = y8e.a(i2);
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
    public final void c(bza bzaVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        TaskCompletionSource taskCompletionSource = this.c;
        ((Map) bzaVar.c).put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new jgc(bzaVar, taskCompletionSource));
    }

    @Override
    public final void d(bhd bhdVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(bhdVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(eid.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override
    public final vb4[] f(bhd bhdVar) {
        return this.b.a;
    }

    @Override
    public final boolean g(bhd bhdVar) {
        return this.b.b;
    }

    @Override
    public final int h(bhd bhdVar) {
        return this.b.c;
    }
}
