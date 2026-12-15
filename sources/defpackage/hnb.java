package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class hnb extends AsyncTask {
    public final String a;
    public final ne1 b;
    public final pd3 c;
    public final fv8 d;

    public hnb(fv8 fv8Var, String str, ne1 ne1Var, pd3 pd3Var) {
        this.d = fv8Var;
        this.a = str;
        this.b = ne1Var;
        this.c = pd3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        fv8 fv8Var = this.d;
        try {
            ym9 c = knb.c(iaf.a(this.b), new vk9(this.a, (byte) 0));
            Object obj = fv8Var.b;
            return new inb(c, null);
        } catch (lnb e) {
            Object obj2 = fv8Var.b;
            return new inb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        inb inbVar = (inb) obj;
        Object obj2 = this.d.b;
        ym9 ym9Var = inbVar.a;
        pd3 pd3Var = this.c;
        if (ym9Var != null) {
            p pVar = (p) pd3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) ym9Var.c, (String) ym9Var.b);
            bm.f3(new e38(pd3Var, (byte) 11));
            return;
        }
        lnb lnbVar = inbVar.b;
        if (lnbVar != null) {
            pd3Var.I(lnbVar);
        } else {
            pd3Var.I(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
