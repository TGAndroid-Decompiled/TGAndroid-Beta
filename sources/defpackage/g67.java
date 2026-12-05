package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g67 extends ij8 {
    public final k67 a;

    public g67(k67 k67Var) {
        this.a = k67Var;
    }

    @Override
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            k67 k67Var = this.a;
            if (i < k67Var.R.size()) {
                k67Var.y.w((TLRPC.BotInlineResult) k67Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.pj8 M(defpackage.e97 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g67.M(e97, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):pj8");
    }
}
