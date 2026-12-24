package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oq1 extends kn8 {
    public final zv1 a;

    public oq1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            zv1 zv1Var = this.a;
            if (i < zv1Var.mb.size()) {
                zv1Var.yb((TLRPC.BotInlineResult) zv1Var.mb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.rn8 M(defpackage.fc7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oq1.M(fc7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):rn8");
    }
}
