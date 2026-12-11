package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class vlb extends AsyncTask {
    public final String a;
    public final je1 b;
    public final w64 c;
    public final uj9 d;

    public vlb(uj9 uj9Var, String str, je1 je1Var, w64 w64Var) {
        this.d = uj9Var;
        this.a = str;
        this.b = je1Var;
        this.c = w64Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        uj9 uj9Var = this.d;
        try {
            op9 c = ylb.c(o8f.a(this.b), new uj9(this.a, (byte) 0));
            Object obj = uj9Var.b;
            return new wlb(c, null);
        } catch (zlb e) {
            Object obj2 = uj9Var.b;
            return new wlb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        wlb wlbVar = (wlb) obj;
        Object obj2 = this.d.b;
        op9 op9Var = wlbVar.a;
        w64 w64Var = this.c;
        if (op9Var != null) {
            p pVar = (p) w64Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) op9Var.c, (String) op9Var.b);
            am.f3(new w48(w64Var, (byte) 9));
            return;
        }
        zlb zlbVar = wlbVar.b;
        if (zlbVar != null) {
            w64Var.T(zlbVar);
        } else {
            w64Var.T(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
