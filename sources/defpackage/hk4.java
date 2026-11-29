package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class hk4 implements o33 {
    public final CancellationToken a;
    public final TaskCompletionSource b;
    public final x56 c;
    public final int d;
    public final Runnable[] e;

    public hk4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, x56 x56Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = x56Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override
    public final void a(Object obj) {
        qw4 qw4Var = (qw4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = qw4Var instanceof to7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if (!(qw4Var instanceof nw4) && !(qw4Var instanceof rw4)) {
            taskCompletionSource.trySetException(qw4Var);
        } else {
            taskCompletionSource.trySetException(new CancellationException());
        }
    }

    @Override
    public final void onResult(Object obj) {
        tw4 tw4Var = (tw4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (!cancellationToken.isCancellationRequested()) {
            try {
                String string = new JSONObject(((Bundle) tw4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
                this.c.run();
                TLRPC.TL_auth_finishFirebasePnvLogin tL_auth_finishFirebasePnvLogin = new TLRPC.TL_auth_finishFirebasePnvLogin();
                tL_auth_finishFirebasePnvLogin.google_token = string;
                int i = this.d;
                fu2 fu2Var = new fu2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_finishFirebasePnvLogin, new lc((byte) 0), new wf2(cancellationToken, taskCompletionSource, (byte) 15), 8), (byte) 3);
                Runnable[] runnableArr = this.e;
                runnableArr[0] = fu2Var;
                if (cancellationToken.isCancellationRequested()) {
                    runnableArr[0].run();
                }
            } catch (Exception e) {
                taskCompletionSource.trySetException(e);
            }
        }
    }
}
