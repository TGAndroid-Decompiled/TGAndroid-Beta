package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public abstract class k88 {
    public static void a(Context context, int i, w7f w7fVar) {
        if (!y21.i) {
            return;
        }
        context.getClass();
        d43 d43Var = new d43(context);
        ze zeVar = new ze(3, null, context);
        zeVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new hkd((byte) 12), new lc((byte) 0), new yb5(zeVar, w7fVar, d43Var, context, i));
    }

    public static void b(boolean[] zArr, io6 io6Var, boolean z, d43 d43Var, Context context, int i, Runnable[] runnableArr, p5d p5dVar, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            io6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            x05 x05Var = new x05(new JSONObject(p5dVar.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(x05Var);
            s05 s05Var = new s05(mn2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                d43Var.d(context, s05Var, cancellationSignal, context.getMainExecutor(), new i88(io6Var, context, i));
                runnableArr[0] = new zk4(cancellationSignal, (byte) 6);
            } catch (Exception e) {
                io6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
            io6Var.a(0L, null, e2.getMessage());
        }
    }
}
