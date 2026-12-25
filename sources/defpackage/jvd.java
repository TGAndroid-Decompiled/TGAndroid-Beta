package defpackage;

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
public final class jvd {
    public xn6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile qz g;
    public volatile qz h;
    public final Semaphore i;
    public final Set j;

    public jvd(SignInHubActivity signInHubActivity, Set set) {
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
            qz qzVar = this.g;
            Executor executor = this.f;
            if (qzVar.b != 1) {
                int F = k09.F(qzVar.b);
                if (F != 1) {
                    if (F != 2) {
                        qac.g("We should never reach this state");
                        return;
                    } else {
                        qac.g("Cannot execute task: the task has already been executed (a task can be executed only once)");
                        return;
                    }
                }
                qac.g("Cannot execute task: the task is already running.");
                return;
            }
            qzVar.b = 2;
            executor.execute(qzVar.a);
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
        qz qzVar = this.h;
        qz qzVar2 = this.g;
        if (qzVar != null) {
            qzVar2.getClass();
            this.g = null;
            return false;
        }
        qzVar2.getClass();
        qz qzVar3 = this.g;
        qzVar3.c.set(true);
        boolean cancel = qzVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new qz(this);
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
