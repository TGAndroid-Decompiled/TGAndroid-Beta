package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class tnb extends AsyncTask {
    public final String a;
    public final ne1 b;
    public final pd3 c;
    public final lv8 d;

    public tnb(lv8 lv8Var, String str, ne1 ne1Var, pd3 pd3Var) {
        this.d = lv8Var;
        this.a = str;
        this.b = ne1Var;
        this.c = pd3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        lv8 lv8Var = this.d;
        try {
            en9 c = wnb.c(waf.a(this.b), new bl9(this.a, (byte) 0));
            Object obj = lv8Var.b;
            return new unb(c, null);
        } catch (xnb e) {
            Object obj2 = lv8Var.b;
            return new unb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        unb unbVar = (unb) obj;
        Object obj2 = this.d.b;
        en9 en9Var = unbVar.a;
        pd3 pd3Var = this.c;
        if (en9Var != null) {
            p pVar = (p) pd3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) en9Var.c, (String) en9Var.b);
            bm.f3(new j28(pd3Var, (byte) 12));
            return;
        }
        xnb xnbVar = unbVar.b;
        if (xnbVar != null) {
            pd3Var.I(xnbVar);
        } else {
            pd3Var.I(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
