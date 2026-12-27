package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class az5 extends AsyncTask {
    public final bz5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final nz5 e;

    public az5(nz5 nz5Var, bz5 bz5Var) {
        this.e = nz5Var;
        this.a = bz5Var;
        this.d = Uri.parse(bz5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new zy5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        nz5 nz5Var = this.e;
        jv3 jv3Var = nz5Var.s;
        if (str != null) {
            jv3Var.b(new xe5(this, str, (byte) 19));
        } else if (this.b) {
            jv3Var.b(new ry5(nz5Var, this.a.e, (byte) 1));
        }
        jv3Var.b(new zy5(this, (byte) 1));
    }
}
