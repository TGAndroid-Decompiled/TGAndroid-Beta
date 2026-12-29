package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface h43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var);

    void onGetCredential(Context context, lw8 lw8Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var);

    void onGetCredential(Context context, t05 t05Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var);

    void onPrepareCredential(t05 t05Var, CancellationSignal cancellationSignal, Executor executor, d43 d43Var);
}
