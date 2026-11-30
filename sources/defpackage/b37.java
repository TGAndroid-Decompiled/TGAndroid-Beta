package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b37 extends ye8 {
    public final f37 a;

    public b37(f37 f37Var) {
        this.a = f37Var;
    }

    @Override
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            f37 f37Var = this.a;
            if (i < f37Var.R.size()) {
                f37Var.y.s((TLRPC.BotInlineResult) f37Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.ff8 M(defpackage.y57 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b37.M(y57, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ff8");
    }
}
