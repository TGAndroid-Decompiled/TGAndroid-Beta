package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.m;
public final class k88 extends AsyncTask {
    public final be1 a;
    public final m b;

    public k88(m mVar, be1 be1Var) {
        this.b = mVar;
        this.a = be1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k88.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        m mVar = this.b;
        if (mVar.U0) {
            return;
        }
        if (str == null) {
            sk.t0(rf6.M0(2131746936, null), mVar);
        } else {
            mVar.A0 = str;
            mVar.p0();
        }
        mVar.V0(true, false);
        mVar.R0(false);
    }
}
