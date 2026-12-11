package defpackage;

import android.content.Context;
public final class vh5 extends du4 {
    public final ei5 r;

    public vh5(ei5 ei5Var, Context context, int i) {
        super(context, i);
        this.r = ei5Var;
    }

    @Override
    public final void a(li5 li5Var) {
        super.a(li5Var);
        this.r.w0();
    }

    @Override
    public final void b() {
        super.b();
        this.r.w0();
    }

    @Override
    public final void c(li5 li5Var) {
        ei5 ei5Var = this.r;
        if (li5Var == ei5Var.Y) {
            ei5Var.Y = null;
        }
        if (li5Var == ei5Var.Z) {
            ei5Var.Z = null;
        }
        super.c(li5Var);
        ei5Var.w0();
    }
}
