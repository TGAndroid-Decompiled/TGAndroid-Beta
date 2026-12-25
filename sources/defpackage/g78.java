package defpackage;
public final class g78 implements hg6, ud1 {
    public final cg6 a;
    public final xy4 b;
    public h78 c;
    public final i78 d;

    public g78(i78 i78Var, cg6 cg6Var, xy4 xy4Var) {
        xy4Var.getClass();
        this.d = i78Var;
        this.a = cg6Var;
        this.b = xy4Var;
        cg6Var.a(this);
    }

    @Override
    public final void b(kg6 kg6Var, ag6 ag6Var) {
        if (ag6Var == ag6.ON_START) {
            i78 i78Var = this.d;
            lu luVar = i78Var.b;
            xy4 xy4Var = this.b;
            luVar.addLast(xy4Var);
            h78 h78Var = new h78(i78Var, xy4Var);
            xy4Var.b.add(h78Var);
            i78Var.c();
            xy4Var.c = new f53(0, i78Var, i78.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = h78Var;
        } else if (ag6Var == ag6.ON_STOP) {
            h78 h78Var2 = this.c;
            if (h78Var2 != null) {
                h78Var2.cancel();
            }
        } else if (ag6Var == ag6.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        h78 h78Var = this.c;
        if (h78Var != null) {
            h78Var.cancel();
        }
        this.c = null;
    }
}
