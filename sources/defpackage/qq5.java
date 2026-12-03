package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class qq5 extends AsyncTask {
    public final rq5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final dr5 e;

    public qq5(dr5 dr5Var, rq5 rq5Var) {
        this.e = dr5Var;
        this.a = rq5Var;
        this.d = Uri.parse(rq5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new pq5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        dr5 dr5Var = this.e;
        vq3 vq3Var = dr5Var.s;
        if (str != null) {
            vq3Var.b(new pk5(this, str, (byte) 6));
        } else if (this.b) {
            vq3Var.b(new hq5(dr5Var, this.a.e, (byte) 1));
        }
        vq3Var.b(new pq5(this, (byte) 1));
    }
}
