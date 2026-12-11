package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class se4 implements Runnable {
    public final gf4 a;
    public final qe4[] b;
    public final TLRPC.Document c;
    public final vs5 d;
    public final Object e;
    public final int f;
    public final re4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public se4(gf4 gf4Var, qe4[] qe4VarArr, TLRPC.Document document, vs5 vs5Var, Object obj, int i, re4 re4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = gf4Var;
        this.b = qe4VarArr;
        this.c = document;
        this.d = vs5Var;
        this.e = obj;
        this.f = i;
        this.h = re4Var;
        this.n = j;
        this.r = z;
        this.s = i2;
        this.w = countDownLatch;
    }

    @Override
    public final void run() {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        long j;
        TLRPC.Document document = this.c;
        vs5 vs5Var = this.d;
        String str = null;
        if (document == null && vs5Var != null) {
            tL_fileLocationToBeDeprecated = vs5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && vs5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && vs5Var != null) {
            j = vs5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, vs5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
