package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p56 implements Runnable {
    public final byte a;
    public final q56 b;
    public final k5 c;
    public final long d;
    public final e e;

    public p56(q56 q56Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = q56Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ol.d3(new p56(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                yg7 s1 = yg7.s1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                le2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(j2));
                yg7.s1(i).j1(j);
                arc.l(M0, null, false, Boolean.valueOf((g1 == null || !g1.b.rtmp_stream) ? true : true), this.b.h, this.e, k5Var);
                return;
        }
    }
}
