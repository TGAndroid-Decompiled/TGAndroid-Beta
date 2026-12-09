package defpackage;
public final class klb implements zg3 {
    @Override
    public final void a(etb etbVar, etb etbVar2, int i) {
        vo6 vo6Var = new vo6();
        for (vo6 vo6Var2 = (vo6) etbVar.f; vo6Var2 != null && vo6Var2 != etbVar2; vo6Var2 = (vo6) vo6Var2.f) {
            vo6Var.b(vo6Var2);
        }
        vo6Var.g();
        vo6 vo6Var3 = (vo6) etbVar.f;
        vo6Var.f = vo6Var3;
        if (vo6Var3 != null) {
            vo6Var3.e = vo6Var;
        }
        vo6Var.e = etbVar;
        etbVar.f = vo6Var;
        vo6 vo6Var4 = (vo6) etbVar.b;
        vo6Var.b = vo6Var4;
        if (((vo6) vo6Var.f) == null) {
            vo6Var4.d = vo6Var;
        }
    }

    @Override
    public final char b() {
        return '~';
    }

    @Override
    public final int c() {
        return 2;
    }

    @Override
    public final int d(yg3 yg3Var, yg3 yg3Var2) {
        if (yg3Var.g >= 2 && yg3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
