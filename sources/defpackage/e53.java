package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface e53 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, u33 u33Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, bv8 bv8Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, qz4 qz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onPrepareCredential(qz4 qz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);
}
