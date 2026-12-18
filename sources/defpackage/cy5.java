package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class cy5 extends AsyncTask {
    public final dy5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final py5 e;

    public cy5(py5 py5Var, dy5 dy5Var) {
        this.e = py5Var;
        this.a = dy5Var;
        this.d = Uri.parse(dy5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new by5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        py5 py5Var = this.e;
        iu3 iu3Var = py5Var.s;
        if (str != null) {
            iu3Var.b(new dg5(this, str, (byte) 17));
        } else if (this.b) {
            iu3Var.b(new tx5(py5Var, this.a.e, (byte) 1));
        }
        iu3Var.b(new by5(this, (byte) 1));
    }
}
