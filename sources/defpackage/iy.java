package defpackage;
public final class iy implements yg3 {
    public final char a;

    public iy(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                return;
            default:
                return;
        }
    }

    @Override
    public final void a(zsb zsbVar, zsb zsbVar2, int i) {
        z44 z44Var;
        String.valueOf(this.a);
        if (i == 1) {
            z44Var = new z44((byte) 0);
        } else {
            z44Var = new z44((byte) 3);
        }
        for (uo6 uo6Var = (uo6) zsbVar.f; uo6Var != null && uo6Var != zsbVar2; uo6Var = (uo6) uo6Var.f) {
            z44Var.b(uo6Var);
        }
        z44Var.g();
        uo6 uo6Var2 = (uo6) zsbVar.f;
        z44Var.f = uo6Var2;
        if (uo6Var2 != null) {
            uo6Var2.e = z44Var;
        }
        z44Var.e = zsbVar;
        zsbVar.f = z44Var;
        uo6 uo6Var3 = (uo6) zsbVar.b;
        z44Var.b = uo6Var3;
        if (((uo6) z44Var.f) == null) {
            uo6Var3.d = z44Var;
        }
    }

    @Override
    public final char b() {
        return this.a;
    }

    @Override
    public final int c() {
        return 1;
    }

    @Override
    public final int d(xg3 xg3Var, xg3 xg3Var2) {
        if (xg3Var.d || xg3Var2.c) {
            int i = xg3Var2.h;
            if (i % 3 != 0 && (xg3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (xg3Var.g >= 2 && xg3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public iy(char c) {
        this.a = c;
    }
}
