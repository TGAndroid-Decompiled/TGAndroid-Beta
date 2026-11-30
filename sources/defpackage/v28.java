package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class v28 {
    public static void a(Context context, int i, ggc ggcVar) {
        if (!g11.i) {
            return;
        }
        context.getClass();
        vj0 vj0Var = new vj0(context, (byte) 1);
        id idVar = new id(3, null, context);
        idVar.q(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new ic((byte) 0), new g65(idVar, ggcVar, vj0Var, context, i));
    }

    public static void b(boolean[] zArr, sj6 sj6Var, boolean z, vj0 vj0Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            sj6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            xw4 xw4Var = new xw4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(xw4Var);
            sw4 sw4Var = new sw4(cm2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                vj0Var.d(context, sw4Var, cancellationSignal, context.getMainExecutor(), new t28(sj6Var, context, i));
                runnableArr[0] = new xw3(cancellationSignal, (byte) 28);
            } catch (Exception e) {
                sj6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
            sj6Var.a(0L, null, e2.getMessage());
        }
    }
}
