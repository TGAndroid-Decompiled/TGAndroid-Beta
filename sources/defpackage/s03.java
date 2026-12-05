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
    public final hd1 d;
    public final u03 e;

    public s03(u03 u03Var, long j, Throwable th, Thread thread, hd1 hd1Var) {
        this.e = u03Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = hd1Var;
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
        zga zgaVar = u03Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        zgaVar.g(this.b, this.c, "crash", new h74(e, j2, c54.a), true);
        try {
            jg4 jg4Var = u03Var.g;
            if (!new File((File) jg4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        hd1 hd1Var = this.d;
        u03Var.a(false, hd1Var, false);
        u03Var.b(new q61().a, Boolean.FALSE);
        if (!u03Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) hd1Var.h).get()).getTask().onSuccessTask((e23) u03Var.e.b, obj);
    }
}
