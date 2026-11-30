package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class o18 {
    public static void a(Context context, int i, zec zecVar) {
        if (!g11.i) {
            return;
        }
        context.getClass();
        vj0 vj0Var = new vj0(context, (byte) 1);
        hd hdVar = new hd(3, null, context);
        hdVar.q(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new hc((byte) 0), new d55(hdVar, zecVar, vj0Var, context, i));
    }

    public static void b(boolean[] zArr, ni6 ni6Var, boolean z, vj0 vj0Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            ni6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            cw4 cw4Var = new cw4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(cw4Var);
            xv4 xv4Var = new xv4(bm2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                vj0Var.d(context, xv4Var, cancellationSignal, context.getMainExecutor(), new m18(ni6Var, context, i));
                runnableArr[0] = new uw3(cancellationSignal, (byte) 28);
            } catch (Exception e) {
                ni6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
            ni6Var.a(0L, null, e2.getMessage());
        }
    }
}
