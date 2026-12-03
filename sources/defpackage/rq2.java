package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rq2 implements jj7, gj7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final as7 d;
    public final Object e;

    public rq2(qd qdVar, e eVar, int i, long j, boolean z) {
        this.d = qdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void i(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((sl3) this.d).Z3(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((qd) this.d).dismiss();
        if (j == 0) {
            return;
        }
        ah7.s1(this.a).Z2(-j, this.b, false, this.c, new jz(eVar, j, (byte) 1));
    }

    public rq2(sl3 sl3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = sl3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
