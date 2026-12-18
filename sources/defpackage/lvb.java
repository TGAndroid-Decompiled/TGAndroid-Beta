package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class lvb extends AsyncTask {
    public final String a;
    public final ef1 b;
    public final hn4 c;
    public final it8 d;

    public lvb(it8 it8Var, String str, ef1 ef1Var, hn4 hn4Var) {
        this.d = it8Var;
        this.a = str;
        this.b = ef1Var;
        this.c = hn4Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        it8 it8Var = this.d;
        try {
            e29 c = ovb.c(mlf.a(this.b), new cv3(this.a, (byte) 2));
            Object obj = it8Var.b;
            return new mvb(c, null);
        } catch (pvb e) {
            Object obj2 = it8Var.b;
            return new mvb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        mvb mvbVar = (mvb) obj;
        Object obj2 = this.d.b;
        e29 e29Var = mvbVar.a;
        hn4 hn4Var = this.c;
        if (e29Var != null) {
            p pVar = (p) hn4Var.b;
            if (pVar.U0) {
                return;
            }
            pVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) e29Var.c, (String) e29Var.b);
            cm.f3(new p88(hn4Var, (byte) 13));
            return;
        }
        pvb pvbVar = mvbVar.b;
        if (pvbVar != null) {
            hn4Var.Q0(pvbVar);
        } else {
            hn4Var.Q0(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
