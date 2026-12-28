package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class kt5 extends AsyncTask {
    public final lt5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final xt5 e;

    public kt5(xt5 xt5Var, lt5 lt5Var) {
        this.e = xt5Var;
        this.a = lt5Var;
        this.d = Uri.parse(lt5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new jt5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        xt5 xt5Var = this.e;
        is3 is3Var = xt5Var.s;
        if (str != null) {
            is3Var.b(new va5(this, str, (byte) 19));
        } else if (this.b) {
            is3Var.b(new ct5(xt5Var, this.a.e, (byte) 1));
        }
        is3Var.b(new jt5(this, (byte) 1));
    }
}
