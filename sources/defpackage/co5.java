package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class co5 extends AsyncTask {
    public final vn5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final ho5 h;

    public co5(ho5 ho5Var, vn5 vn5Var, String str) {
        this.h = ho5Var;
        this.e = true;
        this.a = vn5Var;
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
        Utilities.d.c(new bo5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.d(new zn5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.c(new zn5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            ho5 ho5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = ho5.I;
            ho5Var.s.c(new ln5(ho5Var, str, (byte) 0));
        } else {
            ho5 ho5Var2 = this.h;
            vn5 vn5Var = this.a;
            String str2 = vn5Var.e;
            File file = vn5Var.p;
            ThreadLocal threadLocal2 = ho5.I;
            ho5Var2.s.c(new jv2((byte) 1, 0, file, ho5Var2, str2));
        }
        Utilities.d.c(new ao5(this, bool, (byte) 0));
        this.h.s.d(new zn5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public co5(ho5 ho5Var, vn5 vn5Var, long j) {
        this.h = ho5Var;
        this.e = true;
        this.a = vn5Var;
        this.c = j;
    }
}
