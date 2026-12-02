package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v57 extends bi8 {
    public final z57 a;

    public v57(z57 z57Var) {
        this.a = z57Var;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            z57 z57Var = this.a;
            if (i < z57Var.R.size()) {
                z57Var.y.y((TLRPC.BotInlineResult) z57Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.ii8 M(defpackage.t87 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v57.M(t87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ii8");
    }
}
