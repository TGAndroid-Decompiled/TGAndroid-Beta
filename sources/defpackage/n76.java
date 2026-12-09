package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n76 implements Runnable {
    public final byte a;
    public final o76 b;
    public final k5 c;
    public final long d;
    public final e e;

    public n76(o76 o76Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = o76Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new n76(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                xi7 s1 = xi7.s1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                ue2 g1 = s1.g1(j2, false, null);
                TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(j2));
                xi7.s1(i).j1(j);
                ptc.l(M0, null, false, Boolean.valueOf((g1 == null || !g1.b.rtmp_stream) ? true : true), this.b.h, this.e, k5Var);
                return;
        }
    }
}
