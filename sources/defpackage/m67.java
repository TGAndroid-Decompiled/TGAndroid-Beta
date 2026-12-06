package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m67 extends qj8 {
    public final q67 a;

    public m67(q67 q67Var) {
        this.a = q67Var;
    }

    @Override
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            q67 q67Var = this.a;
            if (i < q67Var.R.size()) {
                q67Var.y.G((TLRPC.BotInlineResult) q67Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.xj8 M(defpackage.k97 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m67.M(k97, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):xj8");
    }
}
