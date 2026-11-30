package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class dgb extends AsyncTask {
    public final String a;
    public final bd1 b;
    public final jj3 c;
    public final us8 d;

    public dgb(us8 us8Var, String str, bd1 bd1Var, jj3 jj3Var) {
        this.d = us8Var;
        this.a = str;
        this.b = bd1Var;
        this.c = jj3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        us8 us8Var = this.d;
        try {
            uq9 c = ggb.c(i2f.a(this.b), new us8(this.a, (byte) 6));
            Object obj = us8Var.b;
            return new egb(c, null);
        } catch (hgb e) {
            Object obj2 = us8Var.b;
            return new egb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        egb egbVar = (egb) obj;
        Object obj2 = this.d.b;
        uq9 uq9Var = egbVar.a;
        jj3 jj3Var = this.c;
        if (uq9Var != null) {
            p pVar = (p) jj3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) uq9Var.c, (String) uq9Var.b);
            gl.d3(new vi7(jj3Var, (byte) 28));
            return;
        }
        hgb hgbVar = egbVar.b;
        if (hgbVar != null) {
            jj3Var.Y(hgbVar);
        } else {
            jj3Var.Y(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
