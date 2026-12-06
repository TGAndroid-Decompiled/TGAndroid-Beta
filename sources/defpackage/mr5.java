package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class mr5 extends AsyncTask {
    public final fr5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final rr5 h;

    public mr5(rr5 rr5Var, fr5 fr5Var, String str) {
        this.h = rr5Var;
        this.e = true;
        this.a = fr5Var;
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
        Utilities.d.b(new lr5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new jr5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new jr5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            rr5 rr5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = rr5.I;
            rr5Var.s.b(new vq5(rr5Var, str, (byte) 0));
        } else {
            rr5 rr5Var2 = this.h;
            fr5 fr5Var = this.a;
            String str2 = fr5Var.e;
            File file = fr5Var.p;
            ThreadLocal threadLocal2 = rr5.I;
            rr5Var2.s.b(new cx2(rr5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new kr5(this, bool, (byte) 0));
        this.h.s.c(new jr5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public mr5(rr5 rr5Var, fr5 fr5Var, long j) {
        this.h = rr5Var;
        this.e = true;
        this.a = fr5Var;
        this.c = j;
    }
}
