package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class fk7 extends FutureTask {
    public final mx a;

    public fk7(mx mxVar, ek7 ek7Var) {
        super(ek7Var);
        this.a = mxVar;
    }

    @Override
    public final void done() {
        mx mxVar = this.a;
        AtomicBoolean atomicBoolean = mxVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                mxVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                mxVar.b(null);
            }
        } catch (ExecutionException e2) {
            hic.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            hic.g("An error occurred while executing doInBackground()", th);
        }
    }
}
