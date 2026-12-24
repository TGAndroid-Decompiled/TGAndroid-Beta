package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ms1 extends wt8 {
    public final yx1 a;

    public ms1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            yx1 yx1Var = this.a;
            if (i < yx1Var.qb.size()) {
                yx1Var.Gb((TLRPC.BotInlineResult) yx1Var.qb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.du8 M(defpackage.fi7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms1.M(fi7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):du8");
    }
}
