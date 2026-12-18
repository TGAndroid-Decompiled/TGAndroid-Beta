package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class tq4 implements e63 {
    public final CancellationToken a;
    public final TaskCompletionSource b;
    public final ps6 c;
    public final int d;
    public final Runnable[] e;

    public tq4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, ps6 ps6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = ps6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override
    public final void b(Object obj) {
        s35 s35Var = (s35) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = s35Var instanceof y08;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if (!(s35Var instanceof p35) && !(s35Var instanceof t35)) {
            taskCompletionSource.trySetException(s35Var);
        } else {
            taskCompletionSource.trySetException(new CancellationException());
        }
    }

    @Override
    public final void onResult(Object obj) {
        v35 v35Var = (v35) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (!cancellationToken.isCancellationRequested()) {
            try {
                String string = new JSONObject(((Bundle) v35Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
                this.c.run();
                TLRPC.TL_auth_finishFirebasePnvLogin tL_auth_finishFirebasePnvLogin = new TLRPC.TL_auth_finishFirebasePnvLogin();
                tL_auth_finishFirebasePnvLogin.google_token = string;
                int i = this.d;
                vw2 vw2Var = new vw2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_finishFirebasePnvLogin, new tc((byte) 0), new ai2(cancellationToken, taskCompletionSource, (byte) 12), 8), (byte) 3);
                Runnable[] runnableArr = this.e;
                runnableArr[0] = vw2Var;
                if (cancellationToken.isCancellationRequested()) {
                    runnableArr[0].run();
                }
            } catch (Exception e) {
                taskCompletionSource.trySetException(e);
            }
        }
    }
}
