package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class pt5 extends AsyncTask {
    public final it5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final ut5 h;

    public pt5(ut5 ut5Var, it5 it5Var, String str) {
        this.h = ut5Var;
        this.e = true;
        this.a = it5Var;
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
        Utilities.d.b(new ot5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new mt5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new mt5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            ut5 ut5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = ut5.I;
            ut5Var.s.b(new ys5(ut5Var, str, (byte) 0));
        } else {
            ut5 ut5Var2 = this.h;
            it5 it5Var = this.a;
            String str2 = it5Var.e;
            File file = it5Var.p;
            ThreadLocal threadLocal2 = ut5.I;
            ut5Var2.s.b(new sx2(ut5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new nt5(this, bool, (byte) 0));
        this.h.s.c(new mt5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public pt5(ut5 ut5Var, it5 it5Var, long j) {
        this.h = ut5Var;
        this.e = true;
        this.a = it5Var;
        this.c = j;
    }
}
