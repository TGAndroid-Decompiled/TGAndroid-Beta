package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class dt7 extends FutureTask {
    public final qy a;

    public dt7(qy qyVar, ct7 ct7Var) {
        super(ct7Var);
        this.a = qyVar;
    }

    @Override
    public final void done() {
        qy qyVar = this.a;
        AtomicBoolean atomicBoolean = qyVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                qyVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                qyVar.b(null);
            }
        } catch (ExecutionException e2) {
            nhc.k("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            nhc.k("An error occurred while executing doInBackground()", th);
        }
    }
}
