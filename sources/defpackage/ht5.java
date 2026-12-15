package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class ht5 extends AsyncTask {
    public final it5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final ut5 e;

    public ht5(ut5 ut5Var, it5 it5Var) {
        this.e = ut5Var;
        this.a = it5Var;
        this.d = Uri.parse(it5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new gt5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        ut5 ut5Var = this.e;
        tr3 tr3Var = ut5Var.s;
        if (str != null) {
            tr3Var.b(new uj5(this, str, (byte) 10));
        } else if (this.b) {
            tr3Var.b(new ys5(ut5Var, this.a.e, (byte) 1));
        }
        tr3Var.b(new gt5(this, (byte) 1));
    }
}
