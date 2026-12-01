package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b57 extends hh8 {
    public final f57 a;

    public b57(f57 f57Var) {
        this.a = f57Var;
    }

    @Override
    public final void L(int i, pjc pjcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            f57 f57Var = this.a;
            if (i < f57Var.R.size()) {
                f57Var.y.z((TLRPC.BotInlineResult) f57Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.oh8 M(defpackage.z77 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b57.M(z77, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):oh8");
    }
}
