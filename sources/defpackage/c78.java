package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class c78 extends AsyncTask {
    public final nd1 a;
    public final p b;

    public c78(p pVar, nd1 nd1Var) {
        this.b = pVar;
        this.a = nd1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c78.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.R0) {
            return;
        }
        if (str == null) {
            ij.t0(ue6.M0(2131747121, null), pVar);
        } else {
            pVar.x0 = str;
            pVar.i0();
        }
        pVar.N0(true, false);
        pVar.J0(false);
    }
}
