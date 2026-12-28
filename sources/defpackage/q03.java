package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class q03 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final wd1 d;
    public final s03 e;

    public q03(s03 s03Var, long j, Throwable th, Thread thread, wd1 wd1Var) {
        this.e = s03Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = wd1Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        s03 s03Var = this.e;
        String e = s03Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        s03Var.c.A();
        lia liaVar = s03Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        liaVar.g(this.b, this.c, "crash", new m84(e, j2, d64.a), true);
        try {
            ai4 ai4Var = s03Var.g;
            if (!new File((File) ai4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        wd1 wd1Var = this.d;
        s03Var.a(false, wd1Var, false);
        s03Var.b(new k71().a, Boolean.FALSE);
        if (!s03Var.b.a()) {
            return Tasks.forResult(null);
        }
        return ((TaskCompletionSource) ((AtomicReference) wd1Var.h).get()).getTask().onSuccessTask((d23) s03Var.e.b, new i75(this, e));
    }
}
