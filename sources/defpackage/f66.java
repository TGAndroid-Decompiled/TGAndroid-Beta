package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class f66 implements Runnable {
    public final byte a;
    public final g66 b;
    public final k5 c;
    public final long d;
    public final e e;

    public f66(g66 g66Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = g66Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ul.e3(new f66(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                qh7 s1 = qh7.s1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                qe2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(j2));
                qh7.s1(i).j1(j);
                xsc.l(M0, null, false, Boolean.valueOf((g1 == null || !g1.b.rtmp_stream) ? true : true), this.b.h, this.e, k5Var);
                return;
        }
    }
}
