package defpackage;

import android.content.Context;
public final class oy8 implements d79 {
    public final byte a = 1;
    public final d79 b;
    public final zd3 c;

    public oy8(zd3 zd3Var, d79 d79Var) {
        this.c = zd3Var;
        this.b = d79Var;
    }

    @Override
    public final Object mo6get() {
        byte b = this.a;
        zd3 zd3Var = this.c;
        d79 d79Var = this.b;
        switch (b) {
            case 0:
                return new ny8((Context) zd3Var.b, (acf) d79Var.mo6get());
            default:
                return new zj9((dt) d79Var.mo6get(), (jz2) zd3Var.b);
        }
    }

    public oy8(d79 d79Var, zd3 zd3Var) {
        this.b = d79Var;
        this.c = zd3Var;
    }
}
