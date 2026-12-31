package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface s23 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, k13 k13Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var);

    void onGetCredential(Context context, dy4 dy4Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var);

    void onGetCredential(Context context, mr8 mr8Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var);

    void onPrepareCredential(dy4 dy4Var, CancellationSignal cancellationSignal, Executor executor, p23 p23Var);
}
