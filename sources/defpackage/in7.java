package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class in7 extends FutureTask {
    public final zy a;

    public in7(zy zyVar, hn7 hn7Var) {
        super(hn7Var);
        this.a = zyVar;
    }

    @Override
    public final void done() {
        zy zyVar = this.a;
        AtomicBoolean atomicBoolean = zyVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                zyVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                zyVar.b(null);
            }
        } catch (ExecutionException e2) {
            wte.i("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            wte.i("An error occurred while executing doInBackground()", th);
        }
    }
}
