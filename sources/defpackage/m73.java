package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface m73 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, b63 b63Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var);

    void onGetCredential(Context context, j39 j39Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var);

    void onGetCredential(Context context, y45 y45Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var);

    void onPrepareCredential(y45 y45Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var);
}
