package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class nt5 extends AsyncTask {
    public final gt5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final st5 h;

    public nt5(st5 st5Var, gt5 gt5Var, String str) {
        this.h = st5Var;
        this.e = true;
        this.a = gt5Var;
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
        Utilities.d.b(new mt5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new kt5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new kt5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            st5 st5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = st5.I;
            st5Var.s.b(new ws5(st5Var, str, (byte) 0));
        } else {
            st5 st5Var2 = this.h;
            gt5 gt5Var = this.a;
            String str2 = gt5Var.e;
            File file = gt5Var.p;
            ThreadLocal threadLocal2 = st5.I;
            st5Var2.s.b(new sx2(st5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new lt5(this, bool, (byte) 0));
        this.h.s.c(new kt5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public nt5(st5 st5Var, gt5 gt5Var, long j) {
        this.h = st5Var;
        this.e = true;
        this.a = gt5Var;
        this.c = j;
    }
}
