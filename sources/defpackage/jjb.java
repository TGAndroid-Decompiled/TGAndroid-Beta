package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class jjb extends AsyncTask {
    public final String a;
    public final zd1 b;
    public final zo3 c;
    public final yc9 d;

    public jjb(yc9 yc9Var, String str, zd1 zd1Var, zo3 zo3Var) {
        this.d = yc9Var;
        this.a = str;
        this.b = zd1Var;
        this.c = zo3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        yc9 yc9Var = this.d;
        try {
            ys9 c = mjb.c(e6f.a(this.b), new lz7(this.a));
            Object obj = yc9Var.b;
            return new kjb(c, null);
        } catch (njb e) {
            Object obj2 = yc9Var.b;
            return new kjb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        kjb kjbVar = (kjb) obj;
        Object obj2 = this.d.b;
        ys9 ys9Var = kjbVar.a;
        zo3 zo3Var = this.c;
        if (ys9Var != null) {
            p pVar = (p) zo3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) ys9Var.c, (String) ys9Var.b);
            ol.d3(new v58(zo3Var, (byte) 2));
            return;
        }
        njb njbVar = kjbVar.b;
        if (njbVar != null) {
            zo3Var.L(njbVar);
        } else {
            zo3Var.L(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
