package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface k73 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, z53 z53Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var);

    void onGetCredential(Context context, j29 j29Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var);

    void onGetCredential(Context context, w45 w45Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var);

    void onPrepareCredential(w45 w45Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var);
}
