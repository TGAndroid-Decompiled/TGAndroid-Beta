package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l86 implements Runnable {
    public final byte a;
    public final m86 b;
    public final k5 c;
    public final long d;
    public final e e;

    public l86(m86 m86Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = m86Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new l86(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                oj7 s1 = oj7.s1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                ze2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(j2));
                oj7.s1(i).j1(j);
                lvc.l(M0, null, false, Boolean.valueOf((g1 == null || !g1.b.rtmp_stream) ? true : true), this.b.h, this.e, k5Var);
                return;
        }
    }
}
