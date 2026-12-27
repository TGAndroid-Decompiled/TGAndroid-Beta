package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lt2 implements us7, rs7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final a38 d;
    public final Object e;

    public lt2(df dfVar, e eVar, int i, long j, boolean z) {
        this.d = dfVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void p(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((zp3) this.d).h4(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((df) this.d).dismiss();
        if (j == 0) {
            return;
        }
        kq7.w1(this.a).d3(-j, this.b, false, this.c, new y00(eVar, j, (byte) 1));
    }

    public lt2(zp3 zp3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = zp3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
