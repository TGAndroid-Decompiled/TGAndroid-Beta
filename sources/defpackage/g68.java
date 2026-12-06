package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class g68 {
    public static void a(Context context, int i, fkc fkcVar) {
        if (!j21.i) {
            return;
        }
        context.getClass();
        ik0 ik0Var = new ik0(context, (byte) 1);
        wd wdVar = new wd(3, null, context);
        wdVar.t(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new sc((byte) 0), new n85(wdVar, fkcVar, ik0Var, context, i));
    }

    public static void b(boolean[] zArr, am6 am6Var, boolean z, ik0 ik0Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            am6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            dz4 dz4Var = new dz4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(dz4Var);
            yy4 yy4Var = new yy4(nn2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                ik0Var.d(context, yy4Var, cancellationSignal, context.getMainExecutor(), new e68(am6Var, context, i));
                runnableArr[0] = new sk4(cancellationSignal, (byte) 1);
            } catch (Exception e) {
                am6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            if4.g(e2, true);
            am6Var.a(0L, null, e2.getMessage());
        }
    }
}
