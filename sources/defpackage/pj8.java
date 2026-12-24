package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class pj8 extends AsyncTask {
    public final eg1 a;
    public final p b;

    public pj8(p pVar, eg1 eg1Var) {
        this.b = pVar;
        this.a = eg1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj8.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.U0) {
            return;
        }
        if (str == null) {
            el.t0(xo6.M0(2131746966, null), pVar);
        } else {
            pVar.A0 = str;
            pVar.p0();
        }
        pVar.V0(true, false);
        pVar.R0(false);
    }
}
