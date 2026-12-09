package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ar2 implements gl7, dl7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final zu7 d;
    public final Object e;

    public ar2(de deVar, e eVar, int i, long j, boolean z) {
        this.d = deVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void g(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((bm3) this.d).Z3(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((de) this.d).dismiss();
        if (j == 0) {
            return;
        }
        xi7.s1(this.a).Z2(-j, this.b, false, this.c, new uz(eVar, j, (byte) 1));
    }

    public ar2(bm3 bm3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = bm3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
