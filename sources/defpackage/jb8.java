package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class jb8 extends AsyncTask {
    public final ne1 a;
    public final p b;

    public jb8(p pVar, ne1 ne1Var) {
        this.b = pVar;
        this.a = ne1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb8.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.R0) {
            return;
        }
        if (str == null) {
            dk.t0(ii6.M0(2131747046, null), pVar);
        } else {
            pVar.x0 = str;
            pVar.j0();
        }
        pVar.O0(true, false);
        pVar.K0(false);
    }
}
