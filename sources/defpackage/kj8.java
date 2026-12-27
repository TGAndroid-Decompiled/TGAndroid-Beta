package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class kj8 extends AsyncTask {
    public final yf1 a;
    public final p b;

    public kj8(p pVar, yf1 yf1Var) {
        this.b = pVar;
        this.a = yf1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj8.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.U0) {
            return;
        }
        if (str == null) {
            dl.t0(qo6.M0(2131746969, null), pVar);
        } else {
            pVar.A0 = str;
            pVar.q0();
        }
        pVar.V0(true, false);
        pVar.R0(false);
    }
}
