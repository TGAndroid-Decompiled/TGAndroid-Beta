package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class fq5 extends AsyncTask {
    public final gq5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final sq5 e;

    public fq5(sq5 sq5Var, gq5 gq5Var) {
        this.e = sq5Var;
        this.a = gq5Var;
        this.d = Uri.parse(gq5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new eq5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        sq5 sq5Var = this.e;
        tq3 tq3Var = sq5Var.s;
        if (str != null) {
            tq3Var.b(new b85(this, str, (byte) 19));
        } else if (this.b) {
            tq3Var.b(new xp5(sq5Var, this.a.e, (byte) 1));
        }
        tq3Var.b(new eq5(this, (byte) 1));
    }
}
