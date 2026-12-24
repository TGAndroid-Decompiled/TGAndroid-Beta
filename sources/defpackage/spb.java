package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class spb extends AsyncTask {
    public final String a;
    public final je1 b;
    public final en4 c;
    public final hm8 d;

    public spb(hm8 hm8Var, String str, je1 je1Var, en4 en4Var) {
        this.d = hm8Var;
        this.a = str;
        this.b = je1Var;
        this.c = en4Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        hm8 hm8Var = this.d;
        try {
            on9 c = vpb.c(cef.a(this.b), new kf3(this.a, (byte) 1));
            Object obj = hm8Var.b;
            return new tpb(c, null);
        } catch (wpb e) {
            Object obj2 = hm8Var.b;
            return new tpb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        tpb tpbVar = (tpb) obj;
        Object obj2 = this.d.b;
        on9 on9Var = tpbVar.a;
        en4 en4Var = this.c;
        if (on9Var != null) {
            p pVar = (p) en4Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) on9Var.c, (String) on9Var.b);
            bm.g3(new a58(en4Var, (byte) 11));
            return;
        }
        wpb wpbVar = tpbVar.b;
        if (wpbVar != null) {
            en4Var.U(wpbVar);
        } else {
            en4Var.U(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
