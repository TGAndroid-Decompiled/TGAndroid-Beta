package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class j13 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final rd1 d;
    public final l13 e;

    public j13(l13 l13Var, long j, Throwable th, Thread thread, rd1 rd1Var) {
        this.e = l13Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = rd1Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        l13 l13Var = this.e;
        String e = l13Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        l13Var.c.u();
        lla llaVar = l13Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        llaVar.g(this.b, this.c, "crash", new c84(e, j2, x54.a), true);
        try {
            eh4 eh4Var = l13Var.g;
            if (!new File((File) eh4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        rd1 rd1Var = this.d;
        l13Var.a(false, rd1Var, false);
        l13Var.b(new a71().a, Boolean.FALSE);
        if (!l13Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).getTask().onSuccessTask((w23) l13Var.e.b, obj);
    }
}
