package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface g43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, x23 x23Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var);

    void onGetCredential(Context context, s05 s05Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var);

    void onGetCredential(Context context, su8 su8Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var);

    void onPrepareCredential(s05 s05Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var);
}
