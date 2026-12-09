package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class ma8 extends AsyncTask {
    public final ke1 a;
    public final p b;

    public ma8(p pVar, ke1 ke1Var) {
        this.b = pVar;
        this.a = ke1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma8.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.R0) {
            return;
        }
        if (str == null) {
            dk.t0(kh6.M0(2131747070, null), pVar);
        } else {
            pVar.x0 = str;
            pVar.i0();
        }
        pVar.N0(true, false);
        pVar.J0(false);
    }
}
