package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface m43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, d33 d33Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var);

    void onGetCredential(Context context, ct8 ct8Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var);

    void onGetCredential(Context context, yy4 yy4Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var);

    void onPrepareCredential(yy4 yy4Var, CancellationSignal cancellationSignal, Executor executor, j43 j43Var);
}
