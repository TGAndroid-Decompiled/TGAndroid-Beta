package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class cq5 extends AsyncTask {
    public final vp5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final hq5 h;

    public cq5(hq5 hq5Var, vp5 vp5Var, String str) {
        this.h = hq5Var;
        this.e = true;
        this.a = vp5Var;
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
        Utilities.d.c(new bq5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.d(new zp5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.c(new zp5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            hq5 hq5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = hq5.I;
            hq5Var.s.c(new lp5(hq5Var, str, (byte) 0));
        } else {
            hq5 hq5Var2 = this.h;
            vp5 vp5Var = this.a;
            String str2 = vp5Var.e;
            File file = vp5Var.p;
            ThreadLocal threadLocal2 = hq5.I;
            hq5Var2.s.c(new ew2(hq5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.c(new aq5(this, bool, (byte) 0));
        this.h.s.d(new zp5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public cq5(hq5 hq5Var, vp5 vp5Var, long j) {
        this.h = hq5Var;
        this.e = true;
        this.a = vp5Var;
        this.c = j;
    }
}
