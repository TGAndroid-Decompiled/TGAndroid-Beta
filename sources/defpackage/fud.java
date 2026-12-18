package defpackage;

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
public final class fud {
    public rm6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile qy g;
    public volatile qy h;
    public final Semaphore i;
    public final Set j;

    public fud(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.i = new Semaphore(0);
        this.j = set;
    }

    public final void a() {
        if (this.h == null && this.g != null) {
            this.g.getClass();
            if (this.f == null) {
                this.f = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            qy qyVar = this.g;
            Executor executor = this.f;
            if (qyVar.b != 1) {
                int F = wz8.F(qyVar.b);
                if (F != 1) {
                    if (F != 2) {
                        wzb.b("We should never reach this state");
                        return;
                    } else {
                        wzb.b("Cannot execute task: the task has already been executed (a task can be executed only once)");
                        return;
                    }
                }
                wzb.b("Cannot execute task: the task is already running.");
                return;
            }
            qyVar.b = 2;
            executor.execute(qyVar.a);
        }
    }

    public final boolean b() {
        if (this.g == null) {
            return false;
        }
        boolean z = this.b;
        if (!z) {
            if (z) {
                c();
            } else {
                this.e = true;
            }
        }
        qy qyVar = this.h;
        qy qyVar2 = this.g;
        if (qyVar != null) {
            qyVar2.getClass();
            this.g = null;
            return false;
        }
        qyVar2.getClass();
        qy qyVar3 = this.g;
        qyVar3.c.set(true);
        boolean cancel = qyVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new qy(this);
        a();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=0}");
        return sb.toString();
    }
}
