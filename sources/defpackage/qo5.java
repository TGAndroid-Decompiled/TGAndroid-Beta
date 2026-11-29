package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class qo5 extends AsyncTask {
    public final ro5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final dp5 e;

    public qo5(dp5 dp5Var, ro5 ro5Var) {
        this.e = dp5Var;
        this.a = ro5Var;
        this.d = Uri.parse(ro5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.c(new po5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        dp5 dp5Var = this.e;
        aq3 aq3Var = dp5Var.s;
        if (str != null) {
            aq3Var.c(new hi5(this, str, (byte) 7));
        } else if (this.b) {
            aq3Var.c(new go5(dp5Var, this.a.e, (byte) 1));
        }
        aq3Var.c(new po5(this, (byte) 1));
    }
}
