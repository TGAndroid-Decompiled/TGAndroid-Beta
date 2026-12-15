package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class onb extends AsyncTask {
    public final String a;
    public final ne1 b;
    public final pd3 c;
    public final iv8 d;

    public onb(iv8 iv8Var, String str, ne1 ne1Var, pd3 pd3Var) {
        this.d = iv8Var;
        this.a = str;
        this.b = ne1Var;
        this.c = pd3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        iv8 iv8Var = this.d;
        try {
            bn9 c = rnb.c(saf.a(this.b), new yk9(this.a, (byte) 0));
            Object obj = iv8Var.b;
            return new pnb(c, null);
        } catch (snb e) {
            Object obj2 = iv8Var.b;
            return new pnb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        pnb pnbVar = (pnb) obj;
        Object obj2 = this.d.b;
        bn9 bn9Var = pnbVar.a;
        pd3 pd3Var = this.c;
        if (bn9Var != null) {
            p pVar = (p) pd3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) bn9Var.c, (String) bn9Var.b);
            bm.f3(new i38(pd3Var, (byte) 11));
            return;
        }
        snb snbVar = pnbVar.b;
        if (snbVar != null) {
            pd3Var.I(snbVar);
        } else {
            pd3Var.I(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
