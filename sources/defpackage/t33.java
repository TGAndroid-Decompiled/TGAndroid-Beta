package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class t33 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final lf1 d;
    public final v33 e;

    public t33(v33 v33Var, long j, Throwable th, Thread thread, lf1 lf1Var) {
        this.e = v33Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = lf1Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        v33 v33Var = this.e;
        String e = v33Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        v33Var.c.g();
        bta btaVar = v33Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        btaVar.g(this.b, this.c, "crash", new ic4(e, j2, z94.a), true);
        try {
            am4 am4Var = v33Var.g;
            if (!new File((File) am4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        lf1 lf1Var = this.d;
        v33Var.a(false, lf1Var, false);
        v33Var.b(new u81().a, Boolean.FALSE);
        if (!v33Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) lf1Var.h).get()).getTask().onSuccessTask((g53) v33Var.e.b, obj);
    }
}
