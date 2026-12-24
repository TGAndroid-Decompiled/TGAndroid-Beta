package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class jz5 extends AsyncTask {
    public final kz5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final wz5 e;

    public jz5(wz5 wz5Var, kz5 kz5Var) {
        this.e = wz5Var;
        this.a = kz5Var;
        this.d = Uri.parse(kz5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new iz5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        wz5 wz5Var = this.e;
        pv3 pv3Var = wz5Var.s;
        if (str != null) {
            pv3Var.b(new ef5(this, str, (byte) 19));
        } else if (this.b) {
            pv3Var.b(new az5(wz5Var, this.a.e, (byte) 1));
        }
        pv3Var.b(new iz5(this, (byte) 1));
    }
}
