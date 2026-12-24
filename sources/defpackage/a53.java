package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface a53 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, q33 q33Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var);

    void onGetCredential(Context context, vw8 vw8Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var);

    void onGetCredential(Context context, xz4 xz4Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var);

    void onPrepareCredential(xz4 xz4Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var);
}
