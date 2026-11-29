package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v37 extends if8 {
    public final z37 a;

    public v37(z37 z37Var) {
        this.a = z37Var;
    }

    @Override
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            z37 z37Var = this.a;
            if (i < z37Var.R.size()) {
                z37Var.y.v((TLRPC.BotInlineResult) z37Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.pf8 M(defpackage.s67 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.M(s67, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):pf8");
    }
}
