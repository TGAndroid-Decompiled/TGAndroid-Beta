package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u57 extends ai8 {
    public final y57 a;

    public u57(y57 y57Var) {
        this.a = y57Var;
    }

    @Override
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            y57 y57Var = this.a;
            if (i < y57Var.R.size()) {
                y57Var.y.y((TLRPC.BotInlineResult) y57Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.hi8 M(defpackage.s87 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u57.M(s87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):hi8");
    }
}
