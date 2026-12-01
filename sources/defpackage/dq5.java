package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class dq5 extends AsyncTask {
    public final wp5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final iq5 h;

    public dq5(iq5 iq5Var, wp5 wp5Var, String str) {
        this.h = iq5Var;
        this.e = true;
        this.a = wp5Var;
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
        Utilities.d.c(new cq5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.d(new aq5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.c(new aq5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            iq5 iq5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = iq5.I;
            iq5Var.s.c(new mp5(iq5Var, str, (byte) 0));
        } else {
            iq5 iq5Var2 = this.h;
            wp5 wp5Var = this.a;
            String str2 = wp5Var.e;
            File file = wp5Var.p;
            ThreadLocal threadLocal2 = iq5.I;
            iq5Var2.s.c(new ew2((byte) 1, 0, file, iq5Var2, str2));
        }
        Utilities.d.c(new bq5(this, bool, (byte) 0));
        this.h.s.d(new aq5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public dq5(iq5 iq5Var, wp5 wp5Var, long j) {
        this.h = iq5Var;
        this.e = true;
        this.a = wp5Var;
        this.c = j;
    }
}
