package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ve6 implements Runnable {
    public final byte a;
    public final we6 b;
    public final k5 c;
    public final long d;
    public final e e;

    public ve6(we6 we6Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = we6Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new ve6(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                cq7 w1 = cq7.w1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                dh2 i1 = w1.i1(j2, false, null);
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(j2));
                cq7.w1(i).n1(j);
                t6d.l(O0, null, false, Boolean.valueOf((i1 == null || !i1.b.rtmp_stream) ? true : true), this.b.h, this.e, k5Var);
                return;
        }
    }
}
