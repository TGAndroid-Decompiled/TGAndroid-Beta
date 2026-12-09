package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
public final class c13 implements Callable {
    public final long a;
    public final Throwable b;
    public final Thread c;
    public final rd1 d;
    public final e13 e;

    public c13(e13 e13Var, long j, Throwable th, Thread thread, rd1 rd1Var) {
        this.e = e13Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = rd1Var;
    }

    @Override
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        e13 e13Var = this.e;
        String e = e13Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        e13Var.c.x();
        fia fiaVar = e13Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        fiaVar.g(this.b, this.c, "crash", new p74(e, j2, k54.a), true);
        try {
            rg4 rg4Var = e13Var.g;
            if (!new File((File) rg4Var.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        rd1 rd1Var = this.d;
        e13Var.a(false, rd1Var, false);
        e13Var.b(new a71().a, Boolean.FALSE);
        if (!e13Var.b.a()) {
            return Tasks.forResult(null);
        }
        ?? obj = new Object();
        obj.a = this;
        return ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).getTask().onSuccessTask((o23) e13Var.e.b, obj);
    }
}
