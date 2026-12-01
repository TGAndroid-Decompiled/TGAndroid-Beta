package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class mib extends AsyncTask {
    public final String a;
    public final nd1 b;
    public final eo3 c;
    public final tm8 d;

    public mib(tm8 tm8Var, String str, nd1 nd1Var, eo3 eo3Var) {
        this.d = tm8Var;
        this.a = str;
        this.b = nd1Var;
        this.c = eo3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        tm8 tm8Var = this.d;
        try {
            ds9 c = pib.c(b5f.a(this.b), new pu2(this.a));
            Object obj = tm8Var.b;
            return new nib(c, null);
        } catch (qib e) {
            Object obj2 = tm8Var.b;
            return new nib(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        nib nibVar = (nib) obj;
        Object obj2 = this.d.b;
        ds9 ds9Var = nibVar.a;
        eo3 eo3Var = this.c;
        if (ds9Var != null) {
            p pVar = (p) eo3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) ds9Var.c, (String) ds9Var.b);
            gl.d3(new b58(eo3Var, (byte) 2));
            return;
        }
        qib qibVar = nibVar.b;
        if (qibVar != null) {
            eo3Var.L(qibVar);
        } else {
            eo3Var.L(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
