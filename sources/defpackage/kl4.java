package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class kl4 implements p23 {
    public final CancellationToken a;
    public final TaskCompletionSource b;
    public final mj6 c;
    public final int d;
    public final Runnable[] e;

    public kl4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, mj6 mj6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = mj6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override
    public final void f(Object obj) {
        by4 by4Var = (by4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = by4Var instanceof as7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if (!(by4Var instanceof yx4) && !(by4Var instanceof cy4)) {
            taskCompletionSource.trySetException(by4Var);
        } else {
            taskCompletionSource.trySetException(new CancellationException());
        }
    }

    @Override
    public final void onResult(Object obj) {
        ey4 ey4Var = (ey4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (!cancellationToken.isCancellationRequested()) {
            try {
                String string = new JSONObject(((Bundle) ey4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
                this.c.run();
                ?? tLMethod = new TLMethod();
                tLMethod.google_token = string;
                int i = this.d;
                pt2 pt2Var = new pt2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new ye2(cancellationToken, taskCompletionSource, (byte) 14), 8), (byte) 3);
                Runnable[] runnableArr = this.e;
                runnableArr[0] = pt2Var;
                if (cancellationToken.isCancellationRequested()) {
                    runnableArr[0].run();
                }
            } catch (Exception e) {
                taskCompletionSource.trySetException(e);
            }
        }
    }
}
