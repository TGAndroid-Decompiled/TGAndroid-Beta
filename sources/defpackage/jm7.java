package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class jm7 extends FutureTask {
    public final ky a;

    public jm7(ky kyVar, im7 im7Var) {
        super(im7Var);
        this.a = kyVar;
    }

    @Override
    public final void done() {
        ky kyVar = this.a;
        AtomicBoolean atomicBoolean = kyVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                kyVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                kyVar.b(null);
            }
        } catch (ExecutionException e2) {
            odc.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            odc.g("An error occurred while executing doInBackground()", th);
        }
    }
}
