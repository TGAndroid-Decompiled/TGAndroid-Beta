package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.m;
public final class fb8 extends AsyncTask {
    public final pe1 a;
    public final m b;

    public fb8(m mVar, pe1 pe1Var) {
        this.b = mVar;
        this.a = pe1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb8.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        m mVar = this.b;
        if (mVar.U0) {
            return;
        }
        if (str == null) {
            qk.t0(ki6.M0(2131746969, null), mVar);
        } else {
            mVar.A0 = str;
            mVar.q0();
        }
        mVar.V0(true, false);
        mVar.R0(false);
    }
}
