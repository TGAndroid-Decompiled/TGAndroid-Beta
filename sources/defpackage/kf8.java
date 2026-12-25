package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_initPasskeyRegistration;
public abstract class kf8 {
    public static void a(Context context, int i, vwc vwcVar) {
        if (!e41.i) {
            return;
        }
        context.getClass();
        h73 h73Var = new h73(context, (byte) 0);
        ef efVar = new ef(3, null, context);
        efVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TLMethod_account_initPasskeyRegistration(), new oc((byte) 0), new hg5(efVar, vwcVar, h73Var, context, i));
    }

    public static void b(boolean[] zArr, uu6 uu6Var, boolean z, h73 h73Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            uu6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            b55 b55Var = new b55(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(b55Var);
            w45 w45Var = new w45(hq2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                h73Var.e(context, w45Var, cancellationSignal, context.getMainExecutor(), new if8(uu6Var, context, i));
                runnableArr[0] = new yo4(cancellationSignal, (byte) 6);
            } catch (Exception e) {
                uu6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
            uu6Var.a(0L, null, e2.getMessage());
        }
    }
}
