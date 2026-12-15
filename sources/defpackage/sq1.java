package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sq1 extends rl8 {
    public final gw1 a;

    public sq1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            gw1 gw1Var = this.a;
            if (i < gw1Var.kb.size()) {
                gw1Var.wb((TLRPC.BotInlineResult) gw1Var.kb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.yl8 M(defpackage.ab7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq1.M(ab7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):yl8");
    }
}
