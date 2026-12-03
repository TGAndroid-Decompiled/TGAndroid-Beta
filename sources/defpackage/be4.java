package defpackage;

import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public final class be4 implements Runnable {
    public final pe4 a;
    public final zd4[] b;
    public final TLRPC.Document c;
    public final cr5 d;
    public final Object e;
    public final int f;
    public final ae4 h;
    public final long n;
    public final boolean r;
    public final int s;
    public final CountDownLatch w;

    public be4(pe4 pe4Var, zd4[] zd4VarArr, TLRPC.Document document, cr5 cr5Var, Object obj, int i, ae4 ae4Var, long j, boolean z, int i2, CountDownLatch countDownLatch) {
        this.a = pe4Var;
        this.b = zd4VarArr;
        this.c = document;
        this.d = cr5Var;
        this.e = obj;
        this.f = i;
        this.h = ae4Var;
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
        cr5 cr5Var = this.d;
        String str = null;
        if (document == null && cr5Var != null) {
            tL_fileLocationToBeDeprecated = cr5Var.f;
        } else {
            tL_fileLocationToBeDeprecated = null;
        }
        if (document == null && cr5Var != null) {
            str = "mp4";
        }
        String str2 = str;
        if (document == null && cr5Var != null) {
            j = cr5Var.r;
        } else {
            j = 0;
        }
        this.b[0] = this.a.a0(document, null, null, tL_fileLocationToBeDeprecated, cr5Var, this.e, str2, j, this.f, this.h, this.n, this.r, this.s);
        this.w.countDown();
    }
}
