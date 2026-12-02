package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class pq5 extends AsyncTask {
    public final qq5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final cr5 e;

    public pq5(cr5 cr5Var, qq5 qq5Var) {
        this.e = cr5Var;
        this.a = qq5Var;
        this.d = Uri.parse(qq5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.c(new oq5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        cr5 cr5Var = this.e;
        uq3 uq3Var = cr5Var.s;
        if (str != null) {
            uq3Var.c(new ok5(this, str, (byte) 6));
        } else if (this.b) {
            uq3Var.c(new gq5(cr5Var, this.a.e, (byte) 1));
        }
        uq3Var.c(new oq5(this, (byte) 1));
    }
}
