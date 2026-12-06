package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class elb extends AsyncTask {
    public final String a;
    public final fe1 b;
    public final ad3 c;
    public final sg9 d;

    public elb(sg9 sg9Var, String str, fe1 fe1Var, ad3 ad3Var) {
        this.d = sg9Var;
        this.a = str;
        this.b = fe1Var;
        this.c = ad3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        sg9 sg9Var = this.d;
        try {
            ou9 c = hlb.c(c8f.a(this.b), new sg9(this.a, (byte) 1));
            Object obj = sg9Var.b;
            return new flb(c, null);
        } catch (ilb e) {
            Object obj2 = sg9Var.b;
            return new flb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        flb flbVar = (flb) obj;
        Object obj2 = this.d.b;
        ou9 ou9Var = flbVar.a;
        ad3 ad3Var = this.c;
        if (ou9Var != null) {
            p pVar = (p) ad3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) ou9Var.c, (String) ou9Var.b);
            ul.e3(new k58(ad3Var, (byte) 7));
            return;
        }
        ilb ilbVar = flbVar.b;
        if (ilbVar != null) {
            ad3Var.R(ilbVar);
        } else {
            ad3Var.R(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
