package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class a78 {
    public static void a(Context context, int i, qkc qkcVar) {
        if (!o21.i) {
            return;
        }
        context.getClass();
        ok0 ok0Var = new ok0(context, (byte) 1);
        ce ceVar = new ce(3, null, context);
        ceVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new sc((byte) 0), new r95(ceVar, qkcVar, ok0Var, context, i));
    }

    public static void b(boolean[] zArr, fn6 fn6Var, boolean z, ok0 ok0Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            fn6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            fz4 fz4Var = new fz4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(fz4Var);
            az4 az4Var = new az4(sn2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                ok0Var.e(context, az4Var, cancellationSignal, context.getMainExecutor(), new y68(fn6Var, context, i));
                runnableArr[0] = new wk4(cancellationSignal, (byte) 1);
            } catch (Exception e) {
                fn6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
            fn6Var.a(0L, null, e2.getMessage());
        }
    }
}
