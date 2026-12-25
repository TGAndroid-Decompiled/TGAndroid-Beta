package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class r33 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final jf1 d;
    public final t33 e;

    public r33(t33 t33Var, long j, Throwable th, Thread thread, jf1 jf1Var) {
        this.e = t33Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = jf1Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        t33 t33Var = this.e;
        String e = t33Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        t33Var.c.g();
        bsa bsaVar = t33Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        bsaVar.g(this.b, this.c, "crash", new gc4(e, j2, x94.a), true);
        try {
            yl4 yl4Var = t33Var.g;
            if (!new File((File) yl4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        jf1 jf1Var = this.d;
        t33Var.a(false, jf1Var, false);
        t33Var.b(new s81().a, Boolean.FALSE);
        if (!t33Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) jf1Var.h).get()).getTask().onSuccessTask((e53) t33Var.e.b, obj);
    }
}
