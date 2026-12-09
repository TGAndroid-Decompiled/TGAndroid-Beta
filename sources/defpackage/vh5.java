package defpackage;

import android.content.Context;
public final class vh5 extends fu4 {
    public final ei5 r;

    public vh5(ei5 ei5Var, Context context, int i) {
        super(context, i);
        this.r = ei5Var;
    }

    @Override
    public final void a(mi5 mi5Var) {
        super.a(mi5Var);
        this.r.v0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.v0();
    }

    @Override
    public final void c(mi5 mi5Var) {
        ei5 ei5Var = this.r;
        if (mi5Var == ei5Var.Y) {
            ei5Var.Y = null;
        }
        if (mi5Var == ei5Var.Z) {
            ei5Var.Z = null;
        }
        super.c(mi5Var);
        ei5Var.v0();
    }
}
