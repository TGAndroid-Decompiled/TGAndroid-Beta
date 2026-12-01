package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class b78 extends AsyncTask {
    public final nd1 a;
    public final p b;

    public b78(p pVar, nd1 nd1Var) {
        this.b = pVar;
        this.a = nd1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b78.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.R0) {
            return;
        }
        if (str == null) {
            ij.t0(ve6.M0(2131747123, null), pVar);
        } else {
            pVar.x0 = str;
            pVar.h0();
        }
        pVar.M0(true, false);
        pVar.I0(false);
    }
}
