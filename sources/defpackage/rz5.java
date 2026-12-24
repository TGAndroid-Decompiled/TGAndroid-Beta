package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class rz5 extends AsyncTask {
    public final kz5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final wz5 h;

    public rz5(wz5 wz5Var, kz5 kz5Var, String str) {
        this.h = wz5Var;
        this.e = true;
        this.a = kz5Var;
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
        Utilities.d.b(new qz5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new oz5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new oz5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            wz5 wz5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = wz5.I;
            wz5Var.s.b(new az5(wz5Var, str, (byte) 0));
        } else {
            wz5 wz5Var2 = this.h;
            kz5 kz5Var = this.a;
            String str2 = kz5Var.e;
            File file = kz5Var.p;
            ThreadLocal threadLocal2 = wz5.I;
            wz5Var2.s.b(new zz2(wz5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new pz5(this, bool, (byte) 0));
        this.h.s.c(new oz5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public rz5(wz5 wz5Var, kz5 kz5Var, long j) {
        this.h = wz5Var;
        this.e = true;
        this.a = kz5Var;
        this.c = j;
    }
}
