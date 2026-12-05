package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class kl7 extends FutureTask {
    public final ay a;

    public kl7(ay ayVar, jl7 jl7Var) {
        super(jl7Var);
        this.a = ayVar;
    }

    @Override
    public final void done() {
        ay ayVar = this.a;
        AtomicBoolean atomicBoolean = ayVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                ayVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                ayVar.b(null);
            }
        } catch (ExecutionException e2) {
            ucc.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            ucc.g("An error occurred while executing doInBackground()", th);
        }
    }
}
