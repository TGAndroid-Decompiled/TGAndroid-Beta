package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uq1 extends nk8 {
    public final hw1 a;

    public uq1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            hw1 hw1Var = this.a;
            if (i < hw1Var.lb.size()) {
                hw1Var.Ab((TLRPC.BotInlineResult) hw1Var.lb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.vk8 M(defpackage.ca7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq1.M(ca7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):vk8");
    }
}
