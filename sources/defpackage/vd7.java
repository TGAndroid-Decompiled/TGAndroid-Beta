package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vd7 extends js8 {
    public final zd7 a;

    public vd7(zd7 zd7Var) {
        this.a = zd7Var;
    }

    @Override
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            zd7 zd7Var = this.a;
            if (i < zd7Var.U.size()) {
                zd7Var.y.s((TLRPC.BotInlineResult) zd7Var.U.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.qs8 M(defpackage.ug7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd7.M(ug7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):qs8");
    }
}
