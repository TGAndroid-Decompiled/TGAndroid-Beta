package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface t23 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, k13 k13Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var);

    void onGetCredential(Context context, ko8 ko8Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var);

    void onGetCredential(Context context, xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var);

    void onPrepareCredential(xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var);
}
