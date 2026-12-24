package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_initPasskeyRegistration;
public abstract class kg8 {
    public static void a(Context context, int i, dyc dycVar) {
        if (!g41.i) {
            return;
        }
        context.getClass();
        j73 j73Var = new j73(context, (byte) 0);
        ef efVar = new ef(3, null, context);
        efVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TLMethod_account_initPasskeyRegistration(), new oc((byte) 0), new lg5(efVar, dycVar, j73Var, context, i));
    }

    public static void b(boolean[] zArr, xu6 xu6Var, boolean z, j73 j73Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            xu6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            d55 d55Var = new d55(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(d55Var);
            y45 y45Var = new y45(jq2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                j73Var.e(context, y45Var, cancellationSignal, context.getMainExecutor(), new ig8(xu6Var, context, i));
                runnableArr[0] = new dp4(cancellationSignal, (byte) 5);
            } catch (Exception e) {
                xu6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
            xu6Var.a(0L, null, e2.getMessage());
        }
    }
}
