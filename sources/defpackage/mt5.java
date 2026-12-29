package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class mt5 extends AsyncTask {
    public final nt5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final zt5 e;

    public mt5(zt5 zt5Var, nt5 nt5Var) {
        this.e = zt5Var;
        this.a = nt5Var;
        this.d = Uri.parse(nt5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new lt5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        zt5 zt5Var = this.e;
        js3 js3Var = zt5Var.s;
        if (str != null) {
            js3Var.b(new va5(this, str, (byte) 19));
        } else if (this.b) {
            js3Var.b(new et5(zt5Var, this.a.e, (byte) 1));
        }
        js3Var.b(new lt5(this, (byte) 1));
    }
}
