package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class l78 {
    public static void a(Context context, int i, zkc zkcVar) {
        if (!o21.i) {
            return;
        }
        context.getClass();
        nk0 nk0Var = new nk0(context, (byte) 1);
        de deVar = new de(3, null, context);
        deVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new tc((byte) 0), new s95(deVar, zkcVar, nk0Var, context, i));
    }

    public static void b(boolean[] zArr, gn6 gn6Var, boolean z, nk0 nk0Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            gn6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            hz4 hz4Var = new hz4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(hz4Var);
            cz4 cz4Var = new cz4(sn2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                nk0Var.e(context, cz4Var, cancellationSignal, context.getMainExecutor(), new j78(gn6Var, context, i));
                runnableArr[0] = new ok4(cancellationSignal, (byte) 3);
            } catch (Exception e) {
                gn6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
            gn6Var.a(0L, null, e2.getMessage());
        }
    }
}
