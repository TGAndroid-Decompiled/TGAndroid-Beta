package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d47 extends gg8 {
    public final h47 a;

    public d47(h47 h47Var) {
        this.a = h47Var;
    }

    @Override
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            h47 h47Var = this.a;
            if (i < h47Var.R.size()) {
                h47Var.y.v((TLRPC.BotInlineResult) h47Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.ng8 M(defpackage.a77 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d47.M(a77, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ng8");
    }
}
