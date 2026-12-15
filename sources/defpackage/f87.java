package defpackage;

import org.telegram.tgnet.TLRPC;
public final class f87 extends ul8 {
    public final j87 a;

    public f87(j87 j87Var) {
        this.a = j87Var;
    }

    @Override
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            j87 j87Var = this.a;
            if (i < j87Var.R.size()) {
                j87Var.y.f((TLRPC.BotInlineResult) j87Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.bm8 M(defpackage.db7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f87.M(db7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):bm8");
    }
}
