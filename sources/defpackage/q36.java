package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q36 implements Runnable {
    public final byte a;
    public final r36 b;
    public final k5 c;
    public final long d;
    public final e e;

    public q36(r36 r36Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = r36Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hm.c3(new q36(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                ye7 t1 = ye7.t1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                be2 h1 = t1.h1(j2, false, null);
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(j2));
                ye7.t1(i).k1(j);
                aoc.l(N0, null, false, Boolean.valueOf((h1 == null || !h1.b.rtmp_stream) ? true : true), this.b.h, this.e, k5Var);
                return;
        }
    }
}
