package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface e53 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, u33 u33Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, cv8 cv8Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, rz4 rz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onPrepareCredential(rz4 rz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);
}
