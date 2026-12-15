package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class ct5 extends AsyncTask {
    public final dt5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final pt5 e;

    public ct5(pt5 pt5Var, dt5 dt5Var) {
        this.e = pt5Var;
        this.a = dt5Var;
        this.d = Uri.parse(dt5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new bt5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        pt5 pt5Var = this.e;
        qr3 qr3Var = pt5Var.s;
        if (str != null) {
            qr3Var.b(new pj5(this, str, (byte) 10));
        } else if (this.b) {
            qr3Var.b(new ts5(pt5Var, this.a.e, (byte) 1));
        }
        qr3Var.b(new bt5(this, (byte) 1));
    }
}
