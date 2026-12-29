package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class cg4 implements Runnable {
    public final pg4 a;
    public final ag4[] b;
    public final TLRPC.Document c;
    public final au5 d;
    public final Object e;
    public final int f;
    public final bg4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public cg4(pg4 pg4Var, ag4[] ag4VarArr, TLRPC.Document document, au5 au5Var, Object obj, int i, bg4 bg4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = pg4Var;
        this.b = ag4VarArr;
        this.c = document;
        this.d = au5Var;
        this.e = obj;
        this.f = i;
        this.h = bg4Var;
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
        au5 au5Var = this.d;
        String str = null;
        if (document == null && au5Var != null) {
            tL_fileLocationToBeDeprecated = au5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && au5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && au5Var != null) {
            j = au5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.b0(document, null, null, tL_fileLocationToBeDeprecated, au5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
