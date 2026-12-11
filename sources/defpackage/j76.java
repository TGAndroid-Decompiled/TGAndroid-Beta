package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class j76 implements Runnable {
    public final byte a;
    public final k76 b;
    public final k5 c;
    public final long d;
    public final e e;

    public j76(k76 k76Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = k76Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                am.f3(new j76(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                li7 s1 = li7.s1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                te2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(j2));
                li7.s1(i).j1(j);
                gtc.l(M0, null, false, Boolean.valueOf((g1 == null || !g1.b.rtmp_stream) ? true : true), this.b.h, this.e, k5Var);
                return;
        }
    }
}
