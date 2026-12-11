package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
public interface q43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, h33 h33Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var);

    void onGetCredential(Context context, az4 az4Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var);

    void onGetCredential(Context context, yt8 yt8Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var);

    void onPrepareCredential(az4 az4Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var);
}
