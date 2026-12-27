package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface d73 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, t53 t53Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var);

    void onGetCredential(Context context, f39 f39Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var);

    void onGetCredential(Context context, t45 t45Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var);

    void onPrepareCredential(t45 t45Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var);
}
