package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class qs5 extends AsyncTask {
    public final js5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final vs5 h;

    public qs5(vs5 vs5Var, js5 js5Var, String str) {
        this.h = vs5Var;
        this.e = true;
        this.a = js5Var;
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
        Utilities.d.b(new ps5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new ns5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new ns5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            vs5 vs5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = vs5.I;
            vs5Var.s.b(new zr5(vs5Var, str, (byte) 0));
        } else {
            vs5 vs5Var2 = this.h;
            js5 js5Var = this.a;
            String str2 = js5Var.e;
            File file = js5Var.p;
            ThreadLocal threadLocal2 = vs5.I;
            vs5Var2.s.b(new hx2(vs5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new os5(this, bool, (byte) 0));
        this.h.s.c(new ns5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public qs5(vs5 vs5Var, js5 js5Var, long j) {
        this.h = vs5Var;
        this.e = true;
        this.a = js5Var;
        this.c = j;
    }
}
