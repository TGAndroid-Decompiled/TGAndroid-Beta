package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nq1 extends bi8 {
    public final cw1 a;

    public nq1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            cw1 cw1Var = this.a;
            if (i < cw1Var.hb.size()) {
                cw1Var.zb((TLRPC.BotInlineResult) cw1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.ii8 M(defpackage.u87 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq1.M(u87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ii8");
    }
}
