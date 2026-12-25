package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class fz5 extends AsyncTask {
    public final gz5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final sz5 e;

    public fz5(sz5 sz5Var, gz5 gz5Var) {
        this.e = sz5Var;
        this.a = gz5Var;
        this.d = Uri.parse(gz5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new ez5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        sz5 sz5Var = this.e;
        nv3 nv3Var = sz5Var.s;
        if (str != null) {
            nv3Var.b(new af5(this, str, (byte) 19));
        } else if (this.b) {
            nv3Var.b(new wy5(sz5Var, this.a.e, (byte) 1));
        }
        nv3Var.b(new ez5(this, (byte) 1));
    }
}
