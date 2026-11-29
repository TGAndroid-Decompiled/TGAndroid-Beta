package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class ngb extends AsyncTask {
    public final String a;
    public final ae1 b;
    public final a54 c;
    public final et8 d;

    public ngb(et8 et8Var, String str, ae1 ae1Var, a54 a54Var) {
        this.d = et8Var;
        this.a = str;
        this.b = ae1Var;
        this.c = a54Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        et8 et8Var = this.d;
        try {
            gq9 c = qgb.c(u2f.a(this.b), new ae3(this.a));
            Object obj = et8Var.b;
            return new ogb(c, null);
        } catch (rgb e) {
            Object obj2 = et8Var.b;
            return new ogb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        ogb ogbVar = (ogb) obj;
        Object obj2 = this.d.b;
        gq9 gq9Var = ogbVar.a;
        a54 a54Var = this.c;
        if (gq9Var != null) {
            p pVar = (p) a54Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) gq9Var.c, (String) gq9Var.b);
            hm.c3(new z48(a54Var, (byte) 0));
            return;
        }
        rgb rgbVar = ogbVar.b;
        if (rgbVar != null) {
            a54Var.P(rgbVar);
        } else {
            a54Var.P(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
