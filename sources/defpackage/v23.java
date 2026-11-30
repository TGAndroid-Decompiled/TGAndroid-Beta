package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface v23 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, l13 l13Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var);

    void onGetCredential(Context context, sp8 sp8Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var);

    void onGetCredential(Context context, sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var);

    void onPrepareCredential(sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var);
}
