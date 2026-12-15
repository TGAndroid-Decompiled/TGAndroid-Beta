package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface e53 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, u33 u33Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, ev8 ev8Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, tz4 tz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onPrepareCredential(tz4 tz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);
}
