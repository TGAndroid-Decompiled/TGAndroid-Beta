package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
public final class bu7 extends FutureTask {
    public final qz a;

    public bu7(qz qzVar, au7 au7Var) {
        super(au7Var);
        this.a = qzVar;
    }

    @Override
    public final void done() {
        qz qzVar = this.a;
        AtomicBoolean atomicBoolean = qzVar.d;
        try {
            Object obj = get();
            if (!atomicBoolean.get()) {
                qzVar.b(obj);
            }
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (!atomicBoolean.get()) {
                qzVar.b(null);
            }
        } catch (ExecutionException e2) {
            qac.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            qac.h("An error occurred while executing doInBackground()", th);
        }
    }
}
