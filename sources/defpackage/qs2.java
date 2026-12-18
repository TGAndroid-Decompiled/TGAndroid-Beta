package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qs2 implements mr7, jr7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final r18 d;
    public final Object e;

    public qs2(ee eeVar, e eVar, int i, long j, boolean z) {
        this.d = eeVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void m(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((bp3) this.d).h4(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((ee) this.d).dismiss();
        if (j == 0) {
            return;
        }
        ep7.s1(this.a).Z2(-j, this.b, false, this.c, new zz(eVar, j, (byte) 1));
    }

    public qs2(bp3 bp3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = bp3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
