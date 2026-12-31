package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class hk7 extends FutureTask {
    public final vy a;

    public hk7(vy vyVar, gk7 gk7Var) {
        super(gk7Var);
        this.a = vyVar;
    }

    @Override
    public final void done() {
        vy vyVar = this.a;
        AtomicBoolean atomicBoolean = vyVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                vyVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                vyVar.b(null);
            }
        } catch (ExecutionException e2) {
            v8f.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            v8f.h("An error occurred while executing doInBackground()", th);
        }
    }
}
