package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class mxb extends AsyncTask {
    public final String a;
    public final eg1 b;
    public final lo4 c;
    public final dw8 d;

    public mxb(dw8 dw8Var, String str, eg1 eg1Var, lo4 lo4Var) {
        this.d = dw8Var;
        this.a = str;
        this.b = eg1Var;
        this.c = lo4Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        dw8 dw8Var = this.d;
        try {
            xh8 c = pxb.c(znf.a(this.b), new e36(this.a, (byte) 1));
            Object obj = dw8Var.b;
            return new nxb(c, null);
        } catch (qxb e) {
            Object obj2 = dw8Var.b;
            return new nxb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        nxb nxbVar = (nxb) obj;
        Object obj2 = this.d.b;
        xh8 xh8Var = nxbVar.a;
        lo4 lo4Var = this.c;
        if (xh8Var != null) {
            p pVar = (p) lo4Var.b;
            if (pVar.U0) {
                return;
            }
            pVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) xh8Var.c, (String) xh8Var.b);
            cn.g3(new x28(lo4Var, (byte) 19));
            return;
        }
        qxb qxbVar = nxbVar.b;
        if (qxbVar != null) {
            lo4Var.N0(qxbVar);
        } else {
            lo4Var.N0(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
