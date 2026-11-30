package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class fz2 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final v09 d;
    public final hz2 e;

    public fz2(hz2 hz2Var, long j, Throwable th, Thread thread, v09 v09Var) {
        this.e = hz2Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = v09Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        hz2 hz2Var = this.e;
        String e = hz2Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        hz2Var.c.i();
        sca scaVar = hz2Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        scaVar.g(this.b, this.c, "crash", new p54(e, j2, h34.a), true);
        try {
            ce4 ce4Var = hz2Var.g;
            if (!new File((File) ce4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        v09 v09Var = this.d;
        hz2Var.a(false, v09Var, false);
        hz2Var.b(new s51().a, Boolean.FALSE);
        if (!hz2Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) v09Var.h).get()).getTask().onSuccessTask((r03) hz2Var.e.b, obj);
    }
}
