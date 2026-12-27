package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class lu7 extends FutureTask {
    public final oz a;

    public lu7(oz ozVar, ku7 ku7Var) {
        super(ku7Var);
        this.a = ozVar;
    }

    @Override
    public final void done() {
        oz ozVar = this.a;
        AtomicBoolean atomicBoolean = ozVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                ozVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                ozVar.b(null);
            }
        } catch (ExecutionException e2) {
            zwd.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            zwd.h("An error occurred while executing doInBackground()", th);
        }
    }
}
