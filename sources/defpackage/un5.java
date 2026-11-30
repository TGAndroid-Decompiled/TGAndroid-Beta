package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class un5 extends AsyncTask {
    public final vn5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final ho5 e;

    public un5(ho5 ho5Var, vn5 vn5Var) {
        this.e = ho5Var;
        this.a = vn5Var;
        this.d = Uri.parse(vn5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.c(new tn5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        ho5 ho5Var = this.e;
        dp3 dp3Var = ho5Var.s;
        if (str != null) {
            dp3Var.c(new sh5(this, str, (byte) 6));
        } else if (this.b) {
            dp3Var.c(new ln5(ho5Var, this.a.e, (byte) 1));
        }
        dp3Var.c(new tn5(this, (byte) 1));
    }
}
