package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface i43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onGetCredential(Context context, jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onGetCredential(Context context, mr8 mr8Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onPrepareCredential(jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);
}
