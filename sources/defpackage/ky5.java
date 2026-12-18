package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class ky5 extends AsyncTask {
    public final dy5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final py5 h;

    public ky5(py5 py5Var, dy5 dy5Var, String str) {
        this.h = py5Var;
        this.e = true;
        this.a = dy5Var;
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
        Utilities.d.b(new jy5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new hy5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new hy5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            py5 py5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = py5.I;
            py5Var.s.b(new tx5(py5Var, str, (byte) 0));
        } else {
            py5 py5Var2 = this.h;
            dy5 dy5Var = this.a;
            String str2 = dy5Var.e;
            File file = dy5Var.p;
            ThreadLocal threadLocal2 = py5.I;
            py5Var2.s.b(new wy2(py5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new iy5(this, bool, (byte) 0));
        this.h.s.c(new hy5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public ky5(py5 py5Var, dy5 dy5Var, long j) {
        this.h = py5Var;
        this.e = true;
        this.a = dy5Var;
        this.c = j;
    }
}
