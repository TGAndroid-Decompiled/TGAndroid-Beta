package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class gd4 implements Runnable {
    public final ud4 a;
    public final ed4[] b;
    public final TLRPC.Document c;
    public final iq5 d;
    public final Object e;
    public final int f;
    public final fd4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public gd4(ud4 ud4Var, ed4[] ed4VarArr, TLRPC.Document document, iq5 iq5Var, Object obj, int i, fd4 fd4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = ud4Var;
        this.b = ed4VarArr;
        this.c = document;
        this.d = iq5Var;
        this.e = obj;
        this.f = i;
        this.h = fd4Var;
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
        iq5 iq5Var = this.d;
        String str = null;
        if (document == null && iq5Var != null) {
            tL_fileLocationToBeDeprecated = iq5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && iq5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && iq5Var != null) {
            j = iq5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, iq5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
