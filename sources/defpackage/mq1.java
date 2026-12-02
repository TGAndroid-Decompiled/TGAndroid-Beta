package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mq1 extends bi8 {
    public final bw1 a;

    public mq1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            bw1 bw1Var = this.a;
            if (i < bw1Var.hb.size()) {
                bw1Var.zb((TLRPC.BotInlineResult) bw1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.ii8 M(defpackage.t87 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq1.M(t87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ii8");
    }
}
