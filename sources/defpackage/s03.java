package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class s03 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final w89 d;
    public final u03 e;

    public s03(u03 u03Var, long j, Throwable th, Thread thread, w89 w89Var) {
        this.e = u03Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = w89Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        u03 u03Var = this.e;
        String e = u03Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        u03Var.c.A();
        fka fkaVar = u03Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        fkaVar.g(this.b, this.c, "crash", new n84(e, j2, e64.a), true);
        try {
            bi4 bi4Var = u03Var.g;
            if (!new File((File) bi4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        w89 w89Var = this.d;
        u03Var.a(false, w89Var, false);
        u03Var.b(new l71().a, Boolean.FALSE);
        if (!u03Var.b.a()) {
            return Tasks.forResult(null);
        }
        return ((TaskCompletionSource) ((AtomicReference) w89Var.h).get()).getTask().onSuccessTask((e23) u03Var.e.b, new j75(this, e));
    }
}
