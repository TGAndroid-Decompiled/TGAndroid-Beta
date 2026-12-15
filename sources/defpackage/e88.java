package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class e88 {
    public static void a(Context context, int i, qmc qmcVar) {
        if (!o21.i) {
            return;
        }
        context.getClass();
        b53 b53Var = new b53(context, (byte) 0);
        de deVar = new de(3, null, context);
        deVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new tc((byte) 0), new ka5(deVar, qmcVar, b53Var, context, i));
    }

    public static void b(boolean[] zArr, do6 do6Var, boolean z, b53 b53Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            do6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            vz4 vz4Var = new vz4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(vz4Var);
            qz4 qz4Var = new qz4(eo2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                b53Var.d(context, qz4Var, cancellationSignal, context.getMainExecutor(), new c88(do6Var, context, i));
                runnableArr[0] = new kl4(cancellationSignal, (byte) 1);
            } catch (Exception e) {
                do6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            bg4.g(e2, true);
            do6Var.a(0L, null, e2.getMessage());
        }
    }
}
