package defpackage;

import org.telegram.tgnet.TLRPC;
public final class te7 extends ws8 {
    public final xe7 a;

    public te7(xe7 xe7Var) {
        this.a = xe7Var;
    }

    @Override
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            xe7 xe7Var = this.a;
            if (i < xe7Var.U.size()) {
                xe7Var.y.t((TLRPC.BotInlineResult) xe7Var.U.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.dt8 M(defpackage.qh7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te7.M(qh7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):dt8");
    }
}
