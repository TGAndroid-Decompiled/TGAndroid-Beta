package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class mt5 extends AsyncTask {
    public final ft5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final rt5 h;

    public mt5(rt5 rt5Var, ft5 ft5Var, String str) {
        this.h = rt5Var;
        this.e = true;
        this.a = ft5Var;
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
        Utilities.d.b(new lt5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new jt5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new jt5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            rt5 rt5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = rt5.I;
            rt5Var.s.b(new vs5(rt5Var, str, (byte) 0));
        } else {
            rt5 rt5Var2 = this.h;
            ft5 ft5Var = this.a;
            String str2 = ft5Var.e;
            File file = ft5Var.p;
            ThreadLocal threadLocal2 = rt5.I;
            rt5Var2.s.b(new sx2(rt5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new kt5(this, bool, (byte) 0));
        this.h.s.c(new jt5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public mt5(rt5 rt5Var, ft5 ft5Var, long j) {
        this.h = rt5Var;
        this.e = true;
        this.a = ft5Var;
        this.c = j;
    }
}
