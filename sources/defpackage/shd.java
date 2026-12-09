package defpackage;

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
public final class shd {
    public ng6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile ly g;
    public volatile ly h;
    public final Semaphore i;
    public final Set j;

    public shd(SignInHubActivity signInHubActivity, Set set) {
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
            ly lyVar = this.g;
            Executor executor = this.f;
            if (lyVar.b != 1) {
                int F = js8.F(lyVar.b);
                if (F != 1) {
                    if (F != 2) {
                        bqb.d("We should never reach this state");
                        return;
                    } else {
                        bqb.d("Cannot execute task: the task has already been executed (a task can be executed only once)");
                        return;
                    }
                }
                bqb.d("Cannot execute task: the task is already running.");
                return;
            }
            lyVar.b = 2;
            executor.execute(lyVar.a);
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
        ly lyVar = this.h;
        ly lyVar2 = this.g;
        if (lyVar != null) {
            lyVar2.getClass();
            this.g = null;
            return false;
        }
        lyVar2.getClass();
        ly lyVar3 = this.g;
        lyVar3.c.set(true);
        boolean cancel = lyVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new ly(this);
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
