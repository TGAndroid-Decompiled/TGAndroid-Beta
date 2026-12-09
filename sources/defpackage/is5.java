package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class is5 extends AsyncTask {
    public final js5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final vs5 e;

    public is5(vs5 vs5Var, js5 js5Var) {
        this.e = vs5Var;
        this.a = js5Var;
        this.d = Uri.parse(js5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new hs5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        vs5 vs5Var = this.e;
        dr3 dr3Var = vs5Var.s;
        if (str != null) {
            dr3Var.b(new ui5(this, str, (byte) 11));
        } else if (this.b) {
            dr3Var.b(new zr5(vs5Var, this.a.e, (byte) 1));
        }
        dr3Var.b(new hs5(this, (byte) 1));
    }
}
