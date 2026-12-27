package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public abstract class fg8 {
    public static void a(Context context, int i, jhe jheVar) {
        if (!a41.i) {
            return;
        }
        context.getClass();
        om0 om0Var = new om0(context, (byte) 1);
        df dfVar = new df(3, null, context);
        dfVar.r(500L);
        ConnectionsManager.getInstance(i).sendRequestTyped(new asc((byte) 7), new oc((byte) 0), new dg5(dfVar, jheVar, om0Var, context, i));
    }

    public static void b(boolean[] zArr, qu6 qu6Var, boolean z, om0 om0Var, Context context, int i, Runnable[] runnableArr, jic jicVar, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            qu6Var.a(0L, null, tL_error.text);
            return;
        }
        try {
            y45 y45Var = new y45(new JSONObject(jicVar.options.data).getJSONObject("publicKey").toString());
            ArrayList arrayList = new ArrayList();
            arrayList.add(y45Var);
            t45 t45Var = new t45(bq2.k(arrayList), !z);
            try {
                CancellationSignal cancellationSignal = new CancellationSignal();
                om0Var.e(context, t45Var, cancellationSignal, context.getMainExecutor(), new dg8(qu6Var, context, i));
                runnableArr[0] = new bp4(cancellationSignal, (byte) 4);
            } catch (Exception e) {
                qu6Var.a(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
            qu6Var.a(0L, null, e2.getMessage());
        }
    }
}
