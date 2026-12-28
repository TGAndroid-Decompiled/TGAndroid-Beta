package defpackage;

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
public final class h6g {
    public nh6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile zy g;
    public volatile zy h;
    public final Semaphore i;
    public final Set j;

    public h6g(SignInHubActivity signInHubActivity, Set set) {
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
            zy zyVar = this.g;
            Executor executor = this.f;
            if (zyVar.b != 1) {
                int F = vs8.F(zyVar.b);
                if (F != 1) {
                    if (F != 2) {
                        vce.b("We should never reach this state");
                        return;
                    } else {
                        vce.b("Cannot execute task: the task has already been executed (a task can be executed only once)");
                        return;
                    }
                }
                vce.b("Cannot execute task: the task is already running.");
                return;
            }
            zyVar.b = 2;
            executor.execute(zyVar.a);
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
        zy zyVar = this.h;
        zy zyVar2 = this.g;
        if (zyVar != null) {
            zyVar2.getClass();
            this.g = null;
            return false;
        }
        zyVar2.getClass();
        zy zyVar3 = this.g;
        zyVar3.c.set(true);
        boolean cancel = zyVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new zy(this);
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
