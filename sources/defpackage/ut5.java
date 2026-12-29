package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class ut5 extends AsyncTask {
    public final nt5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final zt5 h;

    public ut5(zt5 zt5Var, nt5 nt5Var, String str) {
        this.h = zt5Var;
        this.e = true;
        this.a = nt5Var;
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
        Utilities.d.b(new tt5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new rt5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new rt5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            zt5 zt5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = zt5.I;
            zt5Var.s.b(new et5(zt5Var, str, (byte) 0));
        } else {
            zt5 zt5Var2 = this.h;
            nt5 nt5Var = this.a;
            String str2 = nt5Var.e;
            File file = nt5Var.p;
            ThreadLocal threadLocal2 = zt5.I;
            zt5Var2.s.b(new yw2(zt5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new st5(this, bool, (byte) 0));
        this.h.s.c(new rt5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public ut5(zt5 zt5Var, nt5 nt5Var, long j) {
        this.h = zt5Var;
        this.e = true;
        this.a = nt5Var;
        this.c = j;
    }
}
