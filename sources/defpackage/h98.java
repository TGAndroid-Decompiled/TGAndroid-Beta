package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class h98 extends AsyncTask {
    public final fe1 a;
    public final p b;

    public h98(p pVar, fe1 fe1Var) {
        this.b = pVar;
        this.a = fe1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h98.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.R0) {
            return;
        }
        if (str == null) {
            xj.t0(fg6.M0(2131747079, null), pVar);
        } else {
            pVar.x0 = str;
            pVar.i0();
        }
        pVar.N0(true, false);
        pVar.J0(false);
    }
}
