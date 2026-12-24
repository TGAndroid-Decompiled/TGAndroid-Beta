package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class tt2 implements ys7, vs7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final f38 d;
    public final Object e;

    public tt2(ef efVar, e eVar, int i, long j, boolean z) {
        this.d = efVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void p(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((gq3) this.d).h4(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((ef) this.d).dismiss();
        if (j == 0) {
            return;
        }
        pq7.v1(this.a).c3(-j, this.b, false, this.c, new a10(eVar, j, (byte) 1));
    }

    public tt2(gq3 gq3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = gq3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
