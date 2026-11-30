package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class khb extends AsyncTask {
    public final String a;
    public final bd1 b;
    public final h44 c;
    public final du8 d;

    public khb(du8 du8Var, String str, bd1 bd1Var, h44 h44Var) {
        this.d = du8Var;
        this.a = str;
        this.b = bd1Var;
        this.c = h44Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        du8 du8Var = this.d;
        try {
            er9 c = nhb.c(b4f.a(this.b), new ed3(this.a));
            Object obj = du8Var.b;
            return new lhb(c, null);
        } catch (ohb e) {
            Object obj2 = du8Var.b;
            return new lhb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        lhb lhbVar = (lhb) obj;
        Object obj2 = this.d.b;
        er9 er9Var = lhbVar.a;
        h44 h44Var = this.c;
        if (er9Var != null) {
            p pVar = (p) h44Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) er9Var.c, (String) er9Var.b);
            hl.d3(new qg7(h44Var, (byte) 29));
            return;
        }
        ohb ohbVar = lhbVar.b;
        if (ohbVar != null) {
            h44Var.Q(ohbVar);
        } else {
            h44Var.Q(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
