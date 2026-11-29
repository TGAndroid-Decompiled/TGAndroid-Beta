package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gq2 implements ih7, fh7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final kp7 d;
    public final Object e;

    public gq2(ie ieVar, e eVar, int i, long j, boolean z) {
        this.d = ieVar;
        this.e = eVar;
        this.a = i;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void A(boolean z) {
        long j = this.b;
        boolean z2 = this.c;
        ((bl3) this.d).Z3(this.a, j, (TLRPC.Chat) this.e, z2, z);
    }

    @Override
    public final void run(long j) {
        e eVar = (e) this.e;
        ((ie) this.d).dismiss();
        if (j == 0) {
            return;
        }
        ye7.t1(this.a).a3(-j, this.b, false, this.c, new jz(eVar, j, (byte) 1));
    }

    public gq2(bl3 bl3Var, int i, TLRPC.Chat chat, long j, boolean z) {
        this.d = bl3Var;
        this.a = i;
        this.e = chat;
        this.b = j;
        this.c = z;
    }
}
