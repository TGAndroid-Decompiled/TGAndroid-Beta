package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class vp5 extends AsyncTask {
    public final wp5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final iq5 e;

    public vp5(iq5 iq5Var, wp5 wp5Var) {
        this.e = iq5Var;
        this.a = wp5Var;
        this.d = Uri.parse(wp5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.c(new up5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        iq5 iq5Var = this.e;
        aq3 aq3Var = iq5Var.s;
        if (str != null) {
            aq3Var.c(new uj5(this, str, (byte) 6));
        } else if (this.b) {
            aq3Var.c(new mp5(iq5Var, this.a.e, (byte) 1));
        }
        aq3Var.c(new up5(this, (byte) 1));
    }
}
