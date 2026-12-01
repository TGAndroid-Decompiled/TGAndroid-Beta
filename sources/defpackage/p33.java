package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface p33 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, f23 f23Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onGetCredential(Context context, ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onGetCredential(Context context, tq8 tq8Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onPrepareCredential(ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);
}
