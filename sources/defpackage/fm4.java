package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class fm4 implements f43 {
    public final CancellationToken a;
    public final TaskCompletionSource b;
    public final e86 c;
    public final int d;
    public final Runnable[] e;

    public fm4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, e86 e86Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = e86Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override
    public final void a(Object obj) {
        qy4 qy4Var = (qy4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = qy4Var instanceof ws7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if (!(qy4Var instanceof ny4) && !(qy4Var instanceof ry4)) {
            taskCompletionSource.trySetException(qy4Var);
        } else {
            taskCompletionSource.trySetException(new CancellationException());
        }
    }

    @Override
    public final void onResult(Object obj) {
        ty4 ty4Var = (ty4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (!cancellationToken.isCancellationRequested()) {
            try {
                String string = new JSONObject(((Bundle) ty4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
                this.c.run();
                TLRPC.TL_auth_finishFirebasePnvLogin tL_auth_finishFirebasePnvLogin = new TLRPC.TL_auth_finishFirebasePnvLogin();
                tL_auth_finishFirebasePnvLogin.google_token = string;
                int i = this.d;
                vu2 vu2Var = new vu2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_finishFirebasePnvLogin, new qc((byte) 0), new gg2(cancellationToken, taskCompletionSource, (byte) 13), 8), (byte) 3);
                Runnable[] runnableArr = this.e;
                runnableArr[0] = vu2Var;
                if (cancellationToken.isCancellationRequested()) {
                    runnableArr[0].run();
                }
            } catch (Exception e) {
                taskCompletionSource.trySetException(e);
            }
        }
    }
}
