package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class bl4 implements l33 {
    public final CancellationToken a;
    public final TaskCompletionSource b;
    public final c96 c;
    public final int d;
    public final Runnable[] e;

    public bl4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, c96 c96Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = c96Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override
    public final void a(Object obj) {
        mx4 mx4Var = (mx4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = mx4Var instanceof tq7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if (!(mx4Var instanceof jx4) && !(mx4Var instanceof nx4)) {
            taskCompletionSource.trySetException(mx4Var);
        } else {
            taskCompletionSource.trySetException(new CancellationException());
        }
    }

    @Override
    public final void onResult(Object obj) {
        px4 px4Var = (px4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (!cancellationToken.isCancellationRequested()) {
            try {
                String string = new JSONObject(((Bundle) px4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
                this.c.run();
                TLRPC.TL_auth_finishFirebasePnvLogin tL_auth_finishFirebasePnvLogin = new TLRPC.TL_auth_finishFirebasePnvLogin();
                tL_auth_finishFirebasePnvLogin.google_token = string;
                int i = this.d;
                cu2 cu2Var = new cu2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_finishFirebasePnvLogin, new hc((byte) 0), new tf2(cancellationToken, taskCompletionSource, (byte) 13), 8), (byte) 3);
                Runnable[] runnableArr = this.e;
                runnableArr[0] = cu2Var;
                if (cancellationToken.isCancellationRequested()) {
                    runnableArr[0].run();
                }
            } catch (Exception e) {
                taskCompletionSource.trySetException(e);
            }
        }
    }
}
