package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d87 extends sl8 {
    public final h87 a;

    public d87(h87 h87Var) {
        this.a = h87Var;
    }

    @Override
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            h87 h87Var = this.a;
            if (i < h87Var.R.size()) {
                h87Var.y.f((TLRPC.BotInlineResult) h87Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.zl8 M(defpackage.bb7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d87.M(bb7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):zl8");
    }
}
