package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h97 extends kn8 {
    public final l97 a;

    public h97(l97 l97Var) {
        this.a = l97Var;
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            l97 l97Var = this.a;
            if (i < l97Var.R.size()) {
                l97Var.y.k((TLRPC.BotInlineResult) l97Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.rn8 M(defpackage.fc7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h97.M(fc7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):rn8");
    }
}
