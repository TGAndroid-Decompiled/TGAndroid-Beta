package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class amb extends AsyncTask {
    public final String a;
    public final ke1 b;
    public final tm4 c;
    public final dk9 d;

    public amb(dk9 dk9Var, String str, ke1 ke1Var, tm4 tm4Var) {
        this.d = dk9Var;
        this.a = str;
        this.b = ke1Var;
        this.c = tm4Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        dk9 dk9Var = this.d;
        try {
            kv9 c = dmb.c(x8f.a(this.b), new dk9(this.a, (byte) 0));
            Object obj = dk9Var.b;
            return new bmb(c, null);
        } catch (emb e) {
            Object obj2 = dk9Var.b;
            return new bmb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        bmb bmbVar = (bmb) obj;
        Object obj2 = this.d.b;
        kv9 kv9Var = bmbVar.a;
        tm4 tm4Var = this.c;
        if (kv9Var != null) {
            p pVar = (p) tm4Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) kv9Var.c, (String) kv9Var.b);
            bm.f3(new o28(tm4Var, (byte) 11));
            return;
        }
        emb embVar = bmbVar.b;
        if (embVar != null) {
            tm4Var.Z(embVar);
        } else {
            tm4Var.Z(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
