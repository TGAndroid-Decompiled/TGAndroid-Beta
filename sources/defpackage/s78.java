package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class s78 extends AsyncTask {
    public final ae1 a;
    public final p b;

    public s78(p pVar, ae1 ae1Var) {
        this.b = pVar;
        this.a = ae1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s78.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.R0) {
            return;
        }
        if (str == null) {
            rj.t0(qf6.M0(2131747118, null), pVar);
        } else {
            pVar.x0 = str;
            pVar.i0();
        }
        pVar.N0(true, false);
        pVar.J0(false);
    }
}
