package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class q48 extends AsyncTask {
    public final bd1 a;
    public final p b;

    public q48(p pVar, bd1 bd1Var) {
        this.b = pVar;
        this.a = bd1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q48.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.R0) {
            return;
        }
        if (str == null) {
            ij.t0(sc6.M0(2131747123, null), pVar);
        } else {
            pVar.x0 = str;
            pVar.g0();
        }
        pVar.M0(true, false);
        pVar.I0(false);
    }
}
