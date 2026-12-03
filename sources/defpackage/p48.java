package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class p48 {
    public static void a(Context context, int i, jic jicVar) {
        if (!e21.i) {
            return;
        }
        context.getClass();
        g43 g43Var = new g43(context, (byte) 0);
        qd qdVar = new qd(3, null, context);
        qdVar.q(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new qc((byte) 0), new z75(qdVar, jicVar, g43Var, context, i));
    }

    public static void b(boolean[] zArr, ll6 ll6Var, boolean z, g43 g43Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            ll6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            py4 py4Var = new py4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(py4Var);
            ky4 ky4Var = new ky4(kn2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                g43Var.d(context, ky4Var, cancellationSignal, context.getMainExecutor(), new n48(ll6Var, context, i));
                runnableArr[0] = new vl4(cancellationSignal, (byte) 0);
            } catch (Exception e) {
                ll6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
            ll6Var.a(0L, null, e2.getMessage());
        }
    }
}
