package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public abstract class ca8 {
    public static void a(Context context, int i, nbf nbfVar) {
        if (!z21.i) {
            return;
        }
        context.getClass();
        e43 e43Var = new e43(context);
        ze zeVar = new ze(3, null, context);
        zeVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new cnd((byte) 12), new lc((byte) 0), new ac5(zeVar, nbfVar, e43Var, context, i));
    }

    public static void b(boolean[] zArr, dp6 dp6Var, boolean z, e43 e43Var, Context context, int i, Runnable[] runnableArr, j8d j8dVar, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            dp6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            y05 y05Var = new y05(new JSONObject(j8dVar.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(y05Var);
            t05 t05Var = new t05(nn2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                e43Var.d(context, t05Var, cancellationSignal, context.getMainExecutor(), new aa8(dp6Var, context, i));
                runnableArr[0] = new al4(cancellationSignal, (byte) 6);
            } catch (Exception e) {
                dp6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
            dp6Var.a(0L, null, e2.getMessage());
        }
    }
}
