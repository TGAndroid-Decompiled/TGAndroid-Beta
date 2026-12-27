package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class fxb extends AsyncTask {
    public final String a;
    public final yf1 b;
    public final kc5 c;
    public final c89 d;

    public fxb(c89 c89Var, String str, yf1 yf1Var, kc5 kc5Var) {
        this.d = c89Var;
        this.a = str;
        this.b = yf1Var;
        this.c = kc5Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        c89 c89Var = this.d;
        try {
            sh8 c = ixb.c(l7h.a(this.b), new dy2(this.a, (byte) 2));
            Object obj = c89Var.b;
            return new gxb(c, null);
        } catch (jxb e) {
            Object obj2 = c89Var.b;
            return new gxb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        gxb gxbVar = (gxb) obj;
        Object obj2 = this.d.b;
        sh8 sh8Var = gxbVar.a;
        kc5 kc5Var = this.c;
        if (sh8Var != null) {
            p pVar = (p) kc5Var.b;
            if (pVar.U0) {
                return;
            }
            pVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) sh8Var.c, (String) sh8Var.b);
            an.h3(new s28(kc5Var, (byte) 19));
            return;
        }
        jxb jxbVar = gxbVar.b;
        if (jxbVar != null) {
            kc5Var.Z0(jxbVar);
        } else {
            kc5Var.Z0(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
