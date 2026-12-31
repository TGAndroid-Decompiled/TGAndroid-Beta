package defpackage;

import org.telegram.tgnet.TLMethod;
public final class q92 extends ei8 {
    public final u92 a;

    public q92(u92 u92Var) {
        this.a = u92Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().t0(true, true);
    }

    @Override
    public final defpackage.li8 M(defpackage.z77 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q92.M(z77, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):li8");
    }

    @Override
    public final boolean N() {
        u92 u92Var = this.a;
        long j = u92Var.G0;
        if (j == 0) {
            return true;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.bot = u92Var.getMessagesController().s1(j);
        tLMethod.id = new x4c((byte) 1);
        u92Var.getConnectionsManager().sendRequest(tLMethod, new hg(this, (byte) 12));
        return false;
    }

    @Override
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override
    public final int x() {
        return 1;
    }
}
