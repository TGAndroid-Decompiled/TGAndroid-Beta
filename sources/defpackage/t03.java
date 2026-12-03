package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class t03 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final hd1 d;
    public final v03 e;

    public t03(v03 v03Var, long j, Throwable th, Thread thread, hd1 hd1Var) {
        this.e = v03Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = hd1Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        v03 v03Var = this.e;
        String e = v03Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        v03Var.c.A();
        sfa sfaVar = v03Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        sfaVar.g(this.b, this.c, "crash", new i74(e, j2, c54.a), true);
        try {
            ag4 ag4Var = v03Var.g;
            if (!new File((File) ag4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        hd1 hd1Var = this.d;
        v03Var.a(false, hd1Var, false);
        v03Var.b(new q61().a, Boolean.FALSE);
        if (!v03Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) hd1Var.h).get()).getTask().onSuccessTask((f23) v03Var.e.b, obj);
    }
}
