package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c87 extends rl8 {
    public final g87 a;

    public c87(g87 g87Var) {
        this.a = g87Var;
    }

    @Override
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            g87 g87Var = this.a;
            if (i < g87Var.R.size()) {
                g87Var.y.f((TLRPC.BotInlineResult) g87Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.yl8 M(defpackage.ab7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c87.M(ab7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):yl8");
    }
}
