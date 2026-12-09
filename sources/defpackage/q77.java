package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q77 extends xk8 {
    public final u77 a;

    public q77(u77 u77Var) {
        this.a = u77Var;
    }

    @Override
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            u77 u77Var = this.a;
            if (i < u77Var.R.size()) {
                u77Var.y.G((TLRPC.BotInlineResult) u77Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.el8 M(defpackage.pa7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q77.M(pa7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):el8");
    }
}
