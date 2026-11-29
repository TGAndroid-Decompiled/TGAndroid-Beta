package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface r33 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, h23 h23Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var);

    void onGetCredential(Context context, so8 so8Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var);

    void onGetCredential(Context context, sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var);

    void onPrepareCredential(sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var);
}
