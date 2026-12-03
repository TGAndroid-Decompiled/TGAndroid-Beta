package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface j43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, z23 z23Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onGetCredential(Context context, ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onGetCredential(Context context, mr8 mr8Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onPrepareCredential(ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);
}
