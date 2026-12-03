package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface i43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onGetCredential(Context context, iy4 iy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onGetCredential(Context context, lr8 lr8Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onPrepareCredential(iy4 iy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);
}
