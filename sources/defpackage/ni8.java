package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class ni8 extends AsyncTask {
    public final cg1 a;
    public final p b;

    public ni8(p pVar, cg1 cg1Var) {
        this.b = pVar;
        this.a = cg1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni8.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.U0) {
            return;
        }
        if (str == null) {
            el.t0(uo6.M0(2131746969, null), pVar);
        } else {
            pVar.A0 = str;
            pVar.p0();
        }
        pVar.V0(true, false);
        pVar.R0(false);
    }
}
