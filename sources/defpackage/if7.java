package defpackage;

import org.telegram.tgnet.TLRPC;
public final class if7 extends wt8 {
    public final mf7 a;

    public if7(mf7 mf7Var) {
        this.a = mf7Var;
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            mf7 mf7Var = this.a;
            if (i < mf7Var.U.size()) {
                mf7Var.y.t((TLRPC.BotInlineResult) mf7Var.U.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.du8 M(defpackage.fi7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if7.M(fi7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):du8");
    }
}
