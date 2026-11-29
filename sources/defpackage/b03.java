package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class b03 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final d19 d;
    public final d03 e;

    public b03(d03 d03Var, long j, Throwable th, Thread thread, d19 d19Var) {
        this.e = d03Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = d19Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        d03 d03Var = this.e;
        String e = d03Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        d03Var.c.l();
        yca ycaVar = d03Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        ycaVar.g(this.b, this.c, "crash", new k64(e, j2, d44.a), true);
        try {
            je4 je4Var = d03Var.g;
            if (!new File((File) je4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        d19 d19Var = this.d;
        d03Var.a(false, d19Var, false);
        d03Var.b(new r61().a, Boolean.FALSE);
        if (!d03Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) d19Var.h).get()).getTask().onSuccessTask((n13) d03Var.e.b, obj);
    }
}
