package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface j43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onGetCredential(Context context, sy4 sy4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onGetCredential(Context context, vs8 vs8Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onPrepareCredential(sy4 sy4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);
}
