package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qe6 implements Runnable {
    public final byte a;
    public final re6 b;
    public final k5 c;
    public final long d;
    public final e e;

    public qe6(re6 re6Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = re6Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                an.h3(new qe6(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                kq7 w1 = kq7.w1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                wg2 i1 = w1.i1(j2, false, null);
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(j2));
                kq7.w1(i).n1(j);
                lre.l(O0, null, false, Boolean.valueOf((i1 == null || !i1.b.rtmp_stream) ? true : true), this.b.h, this.e, k5Var);
                return;
        }
    }
}
