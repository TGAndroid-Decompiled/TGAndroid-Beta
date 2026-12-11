package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class ps5 extends AsyncTask {
    public final is5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final us5 h;

    public ps5(us5 us5Var, is5 is5Var, String str) {
        this.h = us5Var;
        this.e = true;
        this.a = is5Var;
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
        Utilities.d.b(new os5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new ms5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new ms5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            us5 us5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = us5.I;
            us5Var.s.b(new yr5(us5Var, str, (byte) 0));
        } else {
            us5 us5Var2 = this.h;
            is5 is5Var = this.a;
            String str2 = is5Var.e;
            File file = is5Var.p;
            ThreadLocal threadLocal2 = us5.I;
            us5Var2.s.b(new fx2(us5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new ns5(this, bool, (byte) 0));
        this.h.s.c(new ms5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public ps5(us5 us5Var, is5 is5Var, long j) {
        this.h = us5Var;
        this.e = true;
        this.a = is5Var;
        this.c = j;
    }
}
