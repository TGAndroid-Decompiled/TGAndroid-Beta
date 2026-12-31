package defpackage;

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
public final class qhg {
    public de6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile vy g;
    public volatile vy h;
    public final Semaphore i;
    public final Set j;

    public qhg(SignInHubActivity signInHubActivity, Set set) {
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
            vy vyVar = this.g;
            Executor executor = this.f;
            if (vyVar.b != 1) {
                int F = qp8.F(vyVar.b);
                if (F != 1) {
                    if (F != 2) {
                        une.b("We should never reach this state");
                        return;
                    } else {
                        une.b("Cannot execute task: the task has already been executed (a task can be executed only once)");
                        return;
                    }
                }
                une.b("Cannot execute task: the task is already running.");
                return;
            }
            vyVar.b = 2;
            executor.execute(vyVar.a);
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
        vy vyVar = this.h;
        vy vyVar2 = this.g;
        if (vyVar != null) {
            vyVar2.getClass();
            this.g = null;
            return false;
        }
        vyVar2.getClass();
        vy vyVar3 = this.g;
        vyVar3.c.set(true);
        boolean cancel = vyVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new vy(this);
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
