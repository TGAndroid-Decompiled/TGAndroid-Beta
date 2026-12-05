package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class fr5 extends AsyncTask {
    public final yq5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final kr5 h;

    public fr5(kr5 kr5Var, yq5 yq5Var, String str) {
        this.h = kr5Var;
        this.e = true;
        this.a = yq5Var;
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
        Utilities.d.b(new er5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new cr5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new cr5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            kr5 kr5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = kr5.I;
            kr5Var.s.b(new oq5(kr5Var, str, (byte) 0));
        } else {
            kr5 kr5Var2 = this.h;
            yq5 yq5Var = this.a;
            String str2 = yq5Var.e;
            File file = yq5Var.p;
            ThreadLocal threadLocal2 = kr5.I;
            kr5Var2.s.b(new xw2(kr5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new dr5(this, bool, (byte) 0));
        this.h.s.c(new cr5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public fr5(kr5 kr5Var, yq5 yq5Var, long j) {
        this.h = kr5Var;
        this.e = true;
        this.a = yq5Var;
        this.c = j;
    }
}
