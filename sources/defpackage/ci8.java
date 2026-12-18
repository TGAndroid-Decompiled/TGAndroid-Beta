package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class ci8 extends AsyncTask {
    public final ef1 a;
    public final p b;

    public ci8(p pVar, ef1 ef1Var) {
        this.b = pVar;
        this.a = ef1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci8.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.U0) {
            return;
        }
        if (str == null) {
            ek.t0(on6.M0(2131747010, null), pVar);
        } else {
            pVar.A0 = str;
            pVar.p0();
        }
        pVar.V0(true, false);
        pVar.R0(false);
    }
}
