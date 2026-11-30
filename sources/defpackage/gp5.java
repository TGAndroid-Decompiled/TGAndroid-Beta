package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class gp5 extends AsyncTask {
    public final zo5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final lp5 h;

    public gp5(lp5 lp5Var, zo5 zo5Var, String str) {
        this.h = lp5Var;
        this.e = true;
        this.a = zo5Var;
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
        Utilities.d.c(new fp5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gp5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.d(new dp5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.c(new dp5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            lp5 lp5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = lp5.I;
            lp5Var.s.c(new po5(lp5Var, str, (byte) 0));
        } else {
            lp5 lp5Var2 = this.h;
            zo5 zo5Var = this.a;
            String str2 = zo5Var.e;
            File file = zo5Var.p;
            ThreadLocal threadLocal2 = lp5.I;
            lp5Var2.s.c(new lv2((byte) 1, 0, file, lp5Var2, str2));
        }
        Utilities.d.c(new ep5(this, bool, (byte) 0));
        this.h.s.d(new dp5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public gp5(lp5 lp5Var, zo5 zo5Var, long j) {
        this.h = lp5Var;
        this.e = true;
        this.a = zo5Var;
        this.c = j;
    }
}
