package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class kt5 extends AsyncTask {
    public final dt5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final pt5 h;

    public kt5(pt5 pt5Var, dt5 dt5Var, String str) {
        this.h = pt5Var;
        this.e = true;
        this.a = dt5Var;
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
        Utilities.d.b(new jt5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new ht5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new ht5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            pt5 pt5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = pt5.I;
            pt5Var.s.b(new ts5(pt5Var, str, (byte) 0));
        } else {
            pt5 pt5Var2 = this.h;
            dt5 dt5Var = this.a;
            String str2 = dt5Var.e;
            File file = dt5Var.p;
            ThreadLocal threadLocal2 = pt5.I;
            pt5Var2.s.b(new sx2(pt5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new it5(this, bool, (byte) 0));
        this.h.s.c(new ht5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public kt5(pt5 pt5Var, dt5 dt5Var, long j) {
        this.h = pt5Var;
        this.e = true;
        this.a = dt5Var;
        this.c = j;
    }
}
