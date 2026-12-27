package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class l33 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final ff1 d;
    public final n33 e;

    public l33(n33 n33Var, long j, Throwable th, Thread thread, ff1 ff1Var) {
        this.e = n33Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = ff1Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        n33 n33Var = this.e;
        String e = n33Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        n33Var.c.c();
        tsa tsaVar = n33Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        tsaVar.g(this.b, this.c, "crash", new bc4(e, j2, t94.a), true);
        try {
            tl4 tl4Var = n33Var.g;
            if (!new File((File) tl4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        ff1 ff1Var = this.d;
        n33Var.a(false, ff1Var, false);
        n33Var.b(new o81().a, Boolean.FALSE);
        if (!n33Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) ff1Var.h).get()).getTask().onSuccessTask((y43) n33Var.e.b, obj);
    }
}
