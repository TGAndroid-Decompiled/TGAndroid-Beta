package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qq2 implements ij7, fj7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final zr7 d;
    public final Object e;

    public qq2(pd pdVar, e eVar, int i, long j, boolean z) {
        this.d = pdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void i(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((rl3) this.d).Z3(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((pd) this.d).dismiss();
        if (j == 0) {
            return;
        }
        yg7.s1(this.a).Y2(-j, this.b, false, this.c, new iz(eVar, j, (byte) 1));
    }

    public qq2(rl3 rl3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = rl3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
