package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class if4 implements Runnable {
    public final wf4 a;
    public final gf4[] b;
    public final TLRPC.Document c;
    public final st5 d;
    public final Object e;
    public final int f;
    public final hf4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public if4(wf4 wf4Var, gf4[] gf4VarArr, TLRPC.Document document, st5 st5Var, Object obj, int i, hf4 hf4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = wf4Var;
        this.b = gf4VarArr;
        this.c = document;
        this.d = st5Var;
        this.e = obj;
        this.f = i;
        this.h = hf4Var;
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
        st5 st5Var = this.d;
        String str = null;
        if (document == null && st5Var != null) {
            tL_fileLocationToBeDeprecated = st5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && st5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && st5Var != null) {
            j = st5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, st5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
