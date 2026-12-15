package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class et5 extends AsyncTask {
    public final ft5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final rt5 e;

    public et5(rt5 rt5Var, ft5 ft5Var) {
        this.e = rt5Var;
        this.a = ft5Var;
        this.d = Uri.parse(ft5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.et5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new dt5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        rt5 rt5Var = this.e;
        sr3 sr3Var = rt5Var.s;
        if (str != null) {
            sr3Var.b(new rj5(this, str, (byte) 10));
        } else if (this.b) {
            sr3Var.b(new vs5(rt5Var, this.a.e, (byte) 1));
        }
        sr3Var.b(new dt5(this, (byte) 1));
    }
}
