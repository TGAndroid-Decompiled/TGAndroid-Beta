package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class st5 extends AsyncTask {
    public final tt5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final fu5 e;

    public st5(fu5 fu5Var, tt5 tt5Var) {
        this.e = fu5Var;
        this.a = tt5Var;
        this.d = Uri.parse(tt5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new rt5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        fu5 fu5Var = this.e;
        wr3 wr3Var = fu5Var.s;
        if (str != null) {
            wr3Var.b(new ek5(this, str, (byte) 11));
        } else if (this.b) {
            wr3Var.b(new jt5(fu5Var, this.a.e, (byte) 1));
        }
        wr3Var.b(new rt5(this, (byte) 1));
    }
}
