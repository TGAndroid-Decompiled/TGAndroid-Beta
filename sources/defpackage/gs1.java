package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gs1 extends st8 {
    public final rx1 a;

    public gs1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            rx1 rx1Var = this.a;
            if (i < rx1Var.rb.size()) {
                rx1Var.Kb((TLRPC.BotInlineResult) rx1Var.rb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.zt8 M(defpackage.vh7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs1.M(vh7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):zt8");
    }
}
