package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class a58 extends AsyncTask {
    public final ae1 a;
    public final p b;

    public a58(p pVar, ae1 ae1Var) {
        this.b = pVar;
        this.a = ae1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a58.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.R0) {
            return;
        }
        if (str == null) {
            jk.t0(nd6.M0(2131747099, null), pVar);
        } else {
            pVar.x0 = str;
            pVar.i0();
        }
        pVar.N0(true, false);
        pVar.J0(false);
    }
}
