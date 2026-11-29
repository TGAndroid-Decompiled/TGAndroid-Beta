package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lq1 extends if8 {
    public final zv1 a;

    public lq1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            zv1 zv1Var = this.a;
            if (i < zv1Var.gb.size()) {
                zv1Var.zb((TLRPC.BotInlineResult) zv1Var.gb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.pf8 M(defpackage.s67 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lq1.M(s67, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):pf8");
    }
}
