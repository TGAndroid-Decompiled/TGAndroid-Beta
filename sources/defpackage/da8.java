package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class da8 extends AsyncTask {
    public final je1 a;
    public final p b;

    public da8(p pVar, je1 je1Var) {
        this.b = pVar;
        this.a = je1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da8.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.R0) {
            return;
        }
        if (str == null) {
            ck.t0(jh6.M0(2131747062, null), pVar);
        } else {
            pVar.x0 = str;
            pVar.j0();
        }
        pVar.O0(true, false);
        pVar.K0(false);
    }
}
