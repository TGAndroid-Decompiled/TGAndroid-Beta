package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class le4 implements Runnable {
    public final ze4 a;
    public final je4[] b;
    public final TLRPC.Document c;
    public final lr5 d;
    public final Object e;
    public final int f;
    public final ke4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public le4(ze4 ze4Var, je4[] je4VarArr, TLRPC.Document document, lr5 lr5Var, Object obj, int i, ke4 ke4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = ze4Var;
        this.b = je4VarArr;
        this.c = document;
        this.d = lr5Var;
        this.e = obj;
        this.f = i;
        this.h = ke4Var;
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
        lr5 lr5Var = this.d;
        String str = null;
        if (document == null && lr5Var != null) {
            tL_fileLocationToBeDeprecated = lr5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && lr5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && lr5Var != null) {
            j = lr5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, lr5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
