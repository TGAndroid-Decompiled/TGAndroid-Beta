package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class oq5 extends AsyncTask {
    public final pq5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final br5 e;

    public oq5(br5 br5Var, pq5 pq5Var) {
        this.e = br5Var;
        this.a = pq5Var;
        this.d = Uri.parse(pq5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.c(new nq5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        br5 br5Var = this.e;
        uq3 uq3Var = br5Var.s;
        if (str != null) {
            uq3Var.c(new nk5(this, str, (byte) 6));
        } else if (this.b) {
            uq3Var.c(new fq5(br5Var, this.a.e, (byte) 1));
        }
        uq3Var.c(new nq5(this, (byte) 1));
    }
}
