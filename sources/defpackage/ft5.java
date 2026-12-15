package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class ft5 extends AsyncTask {
    public final gt5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final st5 e;

    public ft5(st5 st5Var, gt5 gt5Var) {
        this.e = st5Var;
        this.a = gt5Var;
        this.d = Uri.parse(gt5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ft5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new et5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        st5 st5Var = this.e;
        tr3 tr3Var = st5Var.s;
        if (str != null) {
            tr3Var.b(new sj5(this, str, (byte) 10));
        } else if (this.b) {
            tr3Var.b(new ws5(st5Var, this.a.e, (byte) 1));
        }
        tr3Var.b(new et5(this, (byte) 1));
    }
}
