package defpackage;
public final class flb implements yg3 {
    @Override
    public final void a(zsb zsbVar, zsb zsbVar2, int i) {
        uo6 uo6Var = new uo6();
        for (uo6 uo6Var2 = (uo6) zsbVar.f; uo6Var2 != null && uo6Var2 != zsbVar2; uo6Var2 = (uo6) uo6Var2.f) {
            uo6Var.b(uo6Var2);
        }
        uo6Var.g();
        uo6 uo6Var3 = (uo6) zsbVar.f;
        uo6Var.f = uo6Var3;
        if (uo6Var3 != null) {
            uo6Var3.e = uo6Var;
        }
        uo6Var.e = zsbVar;
        zsbVar.f = uo6Var;
        uo6 uo6Var4 = (uo6) zsbVar.b;
        uo6Var.b = uo6Var4;
        if (((uo6) uo6Var.f) == null) {
            uo6Var4.d = uo6Var;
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
    public final int d(xg3 xg3Var, xg3 xg3Var2) {
        if (xg3Var.g >= 2 && xg3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
