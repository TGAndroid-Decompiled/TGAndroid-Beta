package defpackage;

import org.telegram.tgnet.TLRPC;
public final class np1 extends gg8 {
    public final cv1 a;

    public np1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            cv1 cv1Var = this.a;
            if (i < cv1Var.hb.size()) {
                cv1Var.yb((TLRPC.BotInlineResult) cv1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.ng8 M(defpackage.a77 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np1.M(a77, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ng8");
    }
}
