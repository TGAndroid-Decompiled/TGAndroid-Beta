package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_auth_finishFirebasePnvLogin;
public final class as4 implements i73 {
    public final CancellationToken a;
    public final TaskCompletionSource b;
    public final kt6 c;
    public final int d;
    public final Runnable[] e;

    public as4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, kt6 kt6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = kt6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override
    public final void b(Object obj) {
        w45 w45Var = (w45) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = w45Var instanceof m28;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if (!(w45Var instanceof t45) && !(w45Var instanceof x45)) {
            taskCompletionSource.trySetException(w45Var);
        } else {
            taskCompletionSource.trySetException(new CancellationException());
        }
    }

    @Override
    public final void onResult(Object obj) {
        z45 z45Var = (z45) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (!cancellationToken.isCancellationRequested()) {
            try {
                String string = new JSONObject(((Bundle) z45Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
                this.c.run();
                TLMethod_auth_finishFirebasePnvLogin tLMethod_auth_finishFirebasePnvLogin = new TLMethod_auth_finishFirebasePnvLogin();
                tLMethod_auth_finishFirebasePnvLogin.google_token = string;
                int i = this.d;
                yx2 yx2Var = new yx2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_finishFirebasePnvLogin, new oc((byte) 0), new ej2(cancellationToken, taskCompletionSource, (byte) 14), 8), (byte) 3);
                Runnable[] runnableArr = this.e;
                runnableArr[0] = yx2Var;
                if (cancellationToken.isCancellationRequested()) {
                    runnableArr[0].run();
                }
            } catch (Exception e) {
                taskCompletionSource.trySetException(e);
            }
        }
    }
}
