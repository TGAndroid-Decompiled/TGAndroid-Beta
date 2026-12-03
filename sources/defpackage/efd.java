package defpackage;

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
public final class efd {
    public te6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile ay g;
    public volatile ay h;
    public final Semaphore i;
    public final Set j;

    public efd(SignInHubActivity signInHubActivity, Set set) {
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
            ay ayVar = this.g;
            Executor executor = this.f;
            if (ayVar.b != 1) {
                int F = op8.F(ayVar.b);
                if (F != 1) {
                    if (F != 2) {
                        knb.g("We should never reach this state");
                        return;
                    } else {
                        knb.g("Cannot execute task: the task has already been executed (a task can be executed only once)");
                        return;
                    }
                }
                knb.g("Cannot execute task: the task is already running.");
                return;
            }
            ayVar.b = 2;
            executor.execute(ayVar.a);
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
        ay ayVar = this.h;
        ay ayVar2 = this.g;
        if (ayVar != null) {
            ayVar2.getClass();
            this.g = null;
            return false;
        }
        ayVar2.getClass();
        ay ayVar3 = this.g;
        ayVar3.c.set(true);
        boolean cancel = ayVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new ay(this);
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
