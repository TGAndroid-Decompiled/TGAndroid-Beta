package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class nq5 extends AsyncTask {
    public final gq5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final sq5 h;

    public nq5(sq5 sq5Var, gq5 gq5Var, String str) {
        this.h = sq5Var;
        this.e = true;
        this.a = gq5Var;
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
        Utilities.d.b(new mq5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new kq5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new kq5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            sq5 sq5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = sq5.I;
            sq5Var.s.b(new xp5(sq5Var, str, (byte) 0));
        } else {
            sq5 sq5Var2 = this.h;
            gq5 gq5Var = this.a;
            String str2 = gq5Var.e;
            File file = gq5Var.p;
            ThreadLocal threadLocal2 = sq5.I;
            sq5Var2.s.b(new jv2(sq5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new lq5(this, bool, (byte) 0));
        this.h.s.c(new kq5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public nq5(sq5 sq5Var, gq5 gq5Var, long j) {
        this.h = sq5Var;
        this.e = true;
        this.a = gq5Var;
        this.c = j;
    }
}
