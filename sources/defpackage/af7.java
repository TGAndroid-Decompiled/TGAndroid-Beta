package defpackage;

import org.telegram.tgnet.TLRPC;
public final class af7 extends st8 {
    public final df7 a;

    public af7(df7 df7Var) {
        this.a = df7Var;
    }

    @Override
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            df7 df7Var = this.a;
            if (i < df7Var.U.size()) {
                df7Var.y.w((TLRPC.BotInlineResult) df7Var.U.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.zt8 M(defpackage.vh7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af7.M(vh7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):zt8");
    }
}
