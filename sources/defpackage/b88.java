package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class b88 {
    public static void a(Context context, int i, jmc jmcVar) {
        if (!o21.i) {
            return;
        }
        context.getClass();
        b53 b53Var = new b53(context, (byte) 0);
        de deVar = new de(3, null, context);
        deVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new tc((byte) 0), new ia5(deVar, jmcVar, b53Var, context, i));
    }

    public static void b(boolean[] zArr, bo6 bo6Var, boolean z, b53 b53Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            bo6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            tz4 tz4Var = new tz4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(tz4Var);
            oz4 oz4Var = new oz4(eo2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                b53Var.d(context, oz4Var, cancellationSignal, context.getMainExecutor(), new z78(bo6Var, context, i));
                runnableArr[0] = new il4(cancellationSignal, (byte) 1);
            } catch (Exception e) {
                bo6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
            bo6Var.a(0L, null, e2.getMessage());
        }
    }
}
