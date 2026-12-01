package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c57 extends kh8 {
    public final g57 a;

    public c57(g57 g57Var) {
        this.a = g57Var;
    }

    @Override
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            g57 g57Var = this.a;
            if (i < g57Var.R.size()) {
                g57Var.y.z((TLRPC.BotInlineResult) g57Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.rh8 M(defpackage.a87 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c57.M(a87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):rh8");
    }
}
