package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class er5 extends AsyncTask {
    public final fr5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final rr5 e;

    public er5(rr5 rr5Var, fr5 fr5Var) {
        this.e = rr5Var;
        this.a = fr5Var;
        this.d = Uri.parse(fr5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new dr5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        rr5 rr5Var = this.e;
        ar3 ar3Var = rr5Var.s;
        if (str != null) {
            ar3Var.b(new uh5(this, str, (byte) 8));
        } else if (this.b) {
            ar3Var.b(new vq5(rr5Var, this.a.e, (byte) 1));
        }
        ar3Var.b(new dr5(this, (byte) 1));
    }
}
