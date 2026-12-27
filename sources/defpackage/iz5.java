package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class iz5 extends AsyncTask {
    public final bz5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final nz5 h;

    public iz5(nz5 nz5Var, bz5 bz5Var, String str) {
        this.h = nz5Var;
        this.e = true;
        this.a = bz5Var;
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
        Utilities.d.b(new hz5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new fz5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new fz5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            nz5 nz5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = nz5.I;
            nz5Var.s.b(new ry5(nz5Var, str, (byte) 0));
        } else {
            nz5 nz5Var2 = this.h;
            bz5 bz5Var = this.a;
            String str2 = bz5Var.e;
            File file = bz5Var.p;
            ThreadLocal threadLocal2 = nz5.I;
            nz5Var2.s.b(new rz2(nz5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new gz5(this, bool, (byte) 0));
        this.h.s.c(new fz5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public iz5(nz5 nz5Var, bz5 bz5Var, long j) {
        this.h = nz5Var;
        this.e = true;
        this.a = bz5Var;
        this.c = j;
    }
}
