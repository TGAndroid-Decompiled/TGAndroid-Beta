package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class ijb extends AsyncTask {
    public final String a;
    public final zd1 b;
    public final zo3 c;
    public final xc9 d;

    public ijb(xc9 xc9Var, String str, zd1 zd1Var, zo3 zo3Var) {
        this.d = xc9Var;
        this.a = str;
        this.b = zd1Var;
        this.c = zo3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        xc9 xc9Var = this.d;
        try {
            xs9 c = ljb.c(d6f.a(this.b), new kz7(this.a));
            Object obj = xc9Var.b;
            return new jjb(c, null);
        } catch (mjb e) {
            Object obj2 = xc9Var.b;
            return new jjb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        jjb jjbVar = (jjb) obj;
        Object obj2 = this.d.b;
        xs9 xs9Var = jjbVar.a;
        zo3 zo3Var = this.c;
        if (xs9Var != null) {
            p pVar = (p) zo3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) xs9Var.c, (String) xs9Var.b);
            ol.d3(new u58(zo3Var, (byte) 2));
            return;
        }
        mjb mjbVar = jjbVar.b;
        if (mjbVar != null) {
            zo3Var.L(mjbVar);
        } else {
            zo3Var.L(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
