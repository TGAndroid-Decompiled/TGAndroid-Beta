package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public abstract class o48 {
    public static void a(Context context, int i, iic iicVar) {
        if (!d21.i) {
            return;
        }
        context.getClass();
        f43 f43Var = new f43(context, (byte) 0);
        pd pdVar = new pd(3, null, context);
        pdVar.q(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.initPasskeyRegistration(), new pc((byte) 0), new x75(pdVar, iicVar, f43Var, context, i));
    }

    public static void b(boolean[] zArr, jl6 jl6Var, boolean z, f43 f43Var, Context context, int i, Runnable[] runnableArr, TL_account.passkeyLoginOptions passkeyloginoptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            jl6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            ny4 ny4Var = new ny4(new JSONObject(passkeyloginoptions.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(ny4Var);
            iy4 iy4Var = new iy4(jn2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                f43Var.d(context, iy4Var, cancellationSignal, context.getMainExecutor(), new m48(jl6Var, context, i));
                runnableArr[0] = new ul4(cancellationSignal, (byte) 0);
            } catch (Exception e) {
                jl6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
            jl6Var.a(0L, null, e2.getMessage());
        }
    }
}
