package defpackage;

import android.os.AsyncTask;
import java.util.Locale;
import org.telegram.ui.p;
public final class qib extends AsyncTask {
    public final String a;
    public final nd1 b;
    public final eo3 c;
    public final xm8 d;

    public qib(xm8 xm8Var, String str, nd1 nd1Var, eo3 eo3Var) {
        this.d = xm8Var;
        this.a = str;
        this.b = nd1Var;
        this.c = eo3Var;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Void[] voidArr = (Void[]) objArr;
        xm8 xm8Var = this.d;
        try {
            is9 c = tib.c(f5f.a(this.b), new pu2(this.a));
            Object obj = xm8Var.b;
            return new rib(c, null);
        } catch (uib e) {
            Object obj2 = xm8Var.b;
            return new rib(null, e);
        }
    }

    @Override
    public final void onPostExecute(Object obj) {
        rib ribVar = (rib) obj;
        Object obj2 = this.d.b;
        is9 is9Var = ribVar.a;
        eo3 eo3Var = this.c;
        if (is9Var != null) {
            p pVar = (p) eo3Var.b;
            if (pVar.R0) {
                return;
            }
            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) is9Var.c, (String) is9Var.b);
            gl.d3(new f58(eo3Var, (byte) 3));
            return;
        }
        uib uibVar = ribVar.b;
        if (uibVar != null) {
            eo3Var.L(uibVar);
        } else {
            eo3Var.L(new RuntimeException("Somehow got neither a token response or an error response"));
        }
    }
}
