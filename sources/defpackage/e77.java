package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e77 extends nk8 {
    public final i77 a;

    public e77(i77 i77Var) {
        this.a = i77Var;
    }

    @Override
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            i77 i77Var = this.a;
            if (i < i77Var.R.size()) {
                i77Var.y.E((TLRPC.BotInlineResult) i77Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.vk8 M(defpackage.ca7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e77.M(ca7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):vk8");
    }
}
