package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class nz5 extends AsyncTask {
    public final gz5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final sz5 h;

    public nz5(sz5 sz5Var, gz5 gz5Var, String str) {
        this.h = sz5Var;
        this.e = true;
        this.a = gz5Var;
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
        Utilities.d.b(new mz5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new kz5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new kz5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            sz5 sz5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = sz5.I;
            sz5Var.s.b(new wy5(sz5Var, str, (byte) 0));
        } else {
            sz5 sz5Var2 = this.h;
            gz5 gz5Var = this.a;
            String str2 = gz5Var.e;
            File file = gz5Var.p;
            ThreadLocal threadLocal2 = sz5.I;
            sz5Var2.s.b(new xz2(sz5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new lz5(this, bool, (byte) 0));
        this.h.s.c(new kz5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public nz5(sz5 sz5Var, gz5 gz5Var, long j) {
        this.h = sz5Var;
        this.e = true;
        this.a = gz5Var;
        this.c = j;
    }
}
