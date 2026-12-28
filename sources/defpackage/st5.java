package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class st5 extends AsyncTask {
    public final lt5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final xt5 h;

    public st5(xt5 xt5Var, lt5 lt5Var, String str) {
        this.h = xt5Var;
        this.e = true;
        this.a = lt5Var;
        this.c = 0L;
        this.f = str;
    }

    public final void a(long j, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (j != j2) {
            long j3 = this.d;
            if (j3 != 0 && j3 >= elapsedRealtime - 100) {
                return;
            }
        }
        this.d = elapsedRealtime;
        Utilities.d.b(new rt5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.st5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new pt5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new pt5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            xt5 xt5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = xt5.I;
            xt5Var.s.b(new ct5(xt5Var, str, (byte) 0));
        } else {
            xt5 xt5Var2 = this.h;
            lt5 lt5Var = this.a;
            String str2 = lt5Var.e;
            File file = lt5Var.p;
            ThreadLocal threadLocal2 = xt5.I;
            xt5Var2.s.b(new xw2(xt5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new qt5(this, bool, (byte) 0));
        this.h.s.c(new pt5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public st5(xt5 xt5Var, lt5 lt5Var, long j) {
        this.h = xt5Var;
        this.e = true;
        this.a = lt5Var;
        this.c = j;
    }
}
