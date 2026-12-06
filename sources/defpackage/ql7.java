package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ql7 extends FutureTask {
    public final gy a;

    public ql7(gy gyVar, pl7 pl7Var) {
        super(pl7Var);
        this.a = gyVar;
    }

    @Override
    public final void done() {
        gy gyVar = this.a;
        AtomicBoolean atomicBoolean = gyVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                gyVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                gyVar.b(null);
            }
        } catch (ExecutionException e2) {
            lec.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            lec.g("An error occurred while executing doInBackground()", th);
        }
    }
}
