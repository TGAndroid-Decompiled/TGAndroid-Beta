package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface e53 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, u33 u33Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, oz4 oz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, yu8 yu8Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onPrepareCredential(oz4 oz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);
}
