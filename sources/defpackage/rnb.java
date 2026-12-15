package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class rnb extends AsyncTask {
    public final String a;
    public final ne1 b;
    public final pd3 c;
    public final jv8 d;

    public rnb(jv8 jv8Var, String str, ne1 ne1Var, pd3 pd3Var) {
        this.d = jv8Var;
        this.a = str;
        this.b = ne1Var;
        this.c = pd3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        jv8 jv8Var = this.d;
        try {
            cn9 c = unb.c(uaf.a(this.b), new zk9(this.a, (byte) 0));
            Object obj = jv8Var.b;
            return new snb(c, null);
        } catch (vnb e) {
            Object obj2 = jv8Var.b;
            return new snb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        snb snbVar = (snb) obj;
        Object obj2 = this.d.b;
        cn9 cn9Var = snbVar.a;
        pd3 pd3Var = this.c;
        if (cn9Var != null) {
            p pVar = (p) pd3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) cn9Var.c, (String) cn9Var.b);
            bm.f3(new j38(pd3Var, (byte) 11));
            return;
        }
        vnb vnbVar = snbVar.b;
        if (vnbVar != null) {
            pd3Var.I(vnbVar);
        } else {
            pd3Var.I(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
