package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface s43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, j33 j33Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var);

    void onGetCredential(Context context, cz4 cz4Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var);

    void onGetCredential(Context context, iu8 iu8Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var);

    void onPrepareCredential(cz4 cz4Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var);
}
