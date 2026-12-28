package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.m;
public final class rlb extends AsyncTask {
    public final String a;
    public final pe1 b;
    public final bb8 c;
    public final ph8 d;

    public rlb(ph8 ph8Var, String str, pe1 pe1Var, bb8 bb8Var) {
        this.d = ph8Var;
        this.a = str;
        this.b = pe1Var;
        this.c = bb8Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        ph8 ph8Var = this.d;
        try {
            wa7 c = ulb.c(cyh.a(this.b), new gx5(this.a, false));
            Object obj = ph8Var.b;
            return new slb(c, null);
        } catch (vlb e) {
            Object obj2 = ph8Var.b;
            return new slb(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        slb slbVar = (slb) obj;
        Object obj2 = this.d.b;
        wa7 wa7Var = slbVar.a;
        bb8 bb8Var = this.c;
        if (wa7Var != null) {
            m mVar = bb8Var.a;
            if (mVar.U0) {
                return;
            }
            mVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) wa7Var.c, (String) wa7Var.b);
            nm.h3(new su7(bb8Var, (byte) 21));
            return;
        }
        vlb vlbVar = slbVar.b;
        if (vlbVar != null) {
            bb8Var.a(vlbVar);
        } else {
            bb8Var.a(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
