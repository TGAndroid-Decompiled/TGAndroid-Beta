package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class hs5 extends AsyncTask {
    public final is5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final us5 e;

    public hs5(us5 us5Var, is5 is5Var) {
        this.e = us5Var;
        this.a = is5Var;
        this.d = Uri.parse(is5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new gs5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        us5 us5Var = this.e;
        cr3 cr3Var = us5Var.s;
        if (str != null) {
            cr3Var.b(new ti5(this, str, (byte) 11));
        } else if (this.b) {
            cr3Var.b(new yr5(us5Var, this.a.e, (byte) 1));
        }
        cr3Var.b(new gs5(this, (byte) 1));
    }
}
