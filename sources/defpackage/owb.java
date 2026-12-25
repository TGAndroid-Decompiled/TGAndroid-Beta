package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class owb extends AsyncTask {
    public final String a;
    public final cg1 b;
    public final jo4 c;
    public final dv8 d;

    public owb(dv8 dv8Var, String str, cg1 cg1Var, jo4 jo4Var) {
        this.d = dv8Var;
        this.a = str;
        this.b = cg1Var;
        this.c = jo4Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        dv8 dv8Var = this.d;
        try {
            xg8 c = rwb.c(rmf.a(this.b), new a36(this.a, (byte) 1));
            Object obj = dv8Var.b;
            return new pwb(c, null);
        } catch (swb e) {
            Object obj2 = dv8Var.b;
            return new pwb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        pwb pwbVar = (pwb) obj;
        Object obj2 = this.d.b;
        xg8 xg8Var = pwbVar.a;
        jo4 jo4Var = this.c;
        if (xg8Var != null) {
            p pVar = (p) jo4Var.b;
            if (pVar.U0) {
                return;
            }
            pVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) xg8Var.c, (String) xg8Var.b);
            cn.g3(new p18(jo4Var, (byte) 21));
            return;
        }
        swb swbVar = pwbVar.b;
        if (swbVar != null) {
            jo4Var.N0(swbVar);
        } else {
            jo4Var.N0(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
