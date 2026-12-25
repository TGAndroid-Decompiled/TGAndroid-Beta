package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ks1 extends ws8 {
    public final wx1 a;

    public ks1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            wx1 wx1Var = this.a;
            if (i < wx1Var.qb.size()) {
                wx1Var.Hb((TLRPC.BotInlineResult) wx1Var.qb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.dt8 M(defpackage.qh7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ks1.M(qh7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):dt8");
    }
}
