package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class jf4 implements Runnable {
    public final xf4 a;
    public final hf4[] b;
    public final TLRPC.Document c;
    public final vt5 d;
    public final Object e;
    public final int f;
    public final if4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public jf4(xf4 xf4Var, hf4[] hf4VarArr, TLRPC.Document document, vt5 vt5Var, Object obj, int i, if4 if4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = xf4Var;
        this.b = hf4VarArr;
        this.c = document;
        this.d = vt5Var;
        this.e = obj;
        this.f = i;
        this.h = if4Var;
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
        vt5 vt5Var = this.d;
        String str = null;
        if (document == null && vt5Var != null) {
            tL_fileLocationToBeDeprecated = vt5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && vt5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && vt5Var != null) {
            j = vt5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, vt5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
