package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class up5 extends AsyncTask {
    public final vp5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final hq5 e;

    public up5(hq5 hq5Var, vp5 vp5Var) {
        this.e = hq5Var;
        this.a = vp5Var;
        this.d = Uri.parse(vp5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.up5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.c(new tp5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        hq5 hq5Var = this.e;
        zp3 zp3Var = hq5Var.s;
        if (str != null) {
            zp3Var.c(new tj5(this, str, (byte) 6));
        } else if (this.b) {
            zp3Var.c(new lp5(hq5Var, this.a.e, (byte) 1));
        }
        zp3Var.c(new tp5(this, (byte) 1));
    }
}
