package defpackage;
public final class i57 extends ei8 {
    public final l57 a;

    public i57(l57 l57Var) {
        this.a = l57Var;
    }

    @Override
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            l57 l57Var = this.a;
            if (i < l57Var.U.size()) {
                l57Var.y.S((pmb) l57Var.U.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.li8 M(defpackage.z77 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i57.M(z77, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):li8");
    }
}
