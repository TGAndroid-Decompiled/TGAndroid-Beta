package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pr1 extends js8 {
    public final zw1 a;

    public pr1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            zw1 zw1Var = this.a;
            if (i < zw1Var.ob.size()) {
                zw1Var.Db((TLRPC.BotInlineResult) zw1Var.ob.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.qs8 M(defpackage.ug7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pr1.M(ug7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):qs8");
    }
}
