package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class pib extends AsyncTask {
    public final String a;
    public final nd1 b;
    public final fo3 c;
    public final wm8 d;

    public pib(wm8 wm8Var, String str, nd1 nd1Var, fo3 fo3Var) {
        this.d = wm8Var;
        this.a = str;
        this.b = nd1Var;
        this.c = fo3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        wm8 wm8Var = this.d;
        try {
            gs9 c = sib.c(e5f.a(this.b), new pu2(this.a));
            Object obj = wm8Var.b;
            return new qib(c, null);
        } catch (tib e) {
            Object obj2 = wm8Var.b;
            return new qib(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        qib qibVar = (qib) obj;
        Object obj2 = this.d.b;
        gs9 gs9Var = qibVar.a;
        fo3 fo3Var = this.c;
        if (gs9Var != null) {
            p pVar = (p) fo3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) gs9Var.c, (String) gs9Var.b);
            gl.d3(new a78(fo3Var, (byte) 0));
            return;
        }
        tib tibVar = qibVar.b;
        if (tibVar != null) {
            fo3Var.L(tibVar);
        } else {
            fo3Var.L(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
