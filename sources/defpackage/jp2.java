package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jp2 implements mg7, jg7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final ap7 d;
    public final Object e;

    public jp2(hd hdVar, e eVar, int i, long j, boolean z) {
        this.d = hdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void A(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((dk3) this.d).Y3(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((hd) this.d).dismiss();
        if (j == 0) {
            return;
        }
        ce7.s1(this.a).Z2(-j, this.b, false, this.c, new jy(eVar, j, (byte) 1));
    }

    public jp2(dk3 dk3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = dk3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
