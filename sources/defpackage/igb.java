package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.m;
public final class igb extends AsyncTask {
    public final String a;
    public final be1 b;
    public final f88 c;
    public final je8 d;

    public igb(je8 je8Var, String str, be1 be1Var, f88 f88Var) {
        this.d = je8Var;
        this.a = str;
        this.b = be1Var;
        this.c = f88Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        je8 je8Var = this.d;
        try {
            c27 c = lgb.c(vai.a(this.b), new je8(this.a, (byte) 10));
            Object obj = je8Var.b;
            return new jgb(c, null);
        } catch (mgb e) {
            Object obj2 = je8Var.b;
            return new jgb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        jgb jgbVar = (jgb) obj;
        Object obj2 = this.d.b;
        c27 c27Var = jgbVar.a;
        f88 f88Var = this.c;
        if (c27Var != null) {
            m mVar = f88Var.a;
            if (mVar.U0) {
                return;
            }
            mVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) c27Var.c, (String) c27Var.b);
            pm.h3(new sr7(f88Var, (byte) 20));
            return;
        }
        mgb mgbVar = jgbVar.b;
        if (mgbVar != null) {
            f88Var.a(mgbVar);
        } else {
            f88Var.a(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
