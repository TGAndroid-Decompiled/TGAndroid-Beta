package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class mn7 extends FutureTask {
    public final ly a;

    public mn7(ly lyVar, ln7 ln7Var) {
        super(ln7Var);
        this.a = lyVar;
    }

    @Override
    public final void done() {
        ly lyVar = this.a;
        AtomicBoolean atomicBoolean = lyVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                lyVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                lyVar.b(null);
            }
        } catch (ExecutionException e2) {
            rfc.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            rfc.h("An error occurred while executing doInBackground()", th);
        }
    }
}
