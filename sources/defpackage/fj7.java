package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class fj7 extends FutureTask {
    public final nx a;

    public fj7(nx nxVar, ej7 ej7Var) {
        super(ej7Var);
        this.a = nxVar;
    }

    @Override
    public final void done() {
        nx nxVar = this.a;
        AtomicBoolean atomicBoolean = nxVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                nxVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                nxVar.b(null);
            }
        } catch (ExecutionException e2) {
            fhc.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            fhc.g("An error occurred while executing doInBackground()", th);
        }
    }
}
