package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vq2 implements ak7, xj7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final ut7 d;
    public final Object e;

    public vq2(wd wdVar, e eVar, int i, long j, boolean z) {
        this.d = wdVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void i(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((xl3) this.d).Z3(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((wd) this.d).dismiss();
        if (j == 0) {
            return;
        }
        qh7.s1(this.a).Z2(-j, this.b, false, this.c, new oz(eVar, j, (byte) 1));
    }

    public vq2(xl3 xl3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = xl3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
