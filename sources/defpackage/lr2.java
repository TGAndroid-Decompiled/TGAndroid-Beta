package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lr2 implements wl7, tl7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final qv7 d;
    public final Object e;

    public lr2(de deVar, e eVar, int i, long j, boolean z) {
        this.d = deVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void n(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((om3) this.d).a4(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((de) this.d).dismiss();
        if (j == 0) {
            return;
        }
        oj7.s1(this.a).Z2(-j, this.b, false, this.c, new tz(eVar, j, (byte) 1));
    }

    public lr2(om3 om3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = om3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
