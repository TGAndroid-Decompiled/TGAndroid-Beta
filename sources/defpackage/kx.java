package defpackage;
public final class kx implements vf3 {
    public final char a;

    public kx(byte b) {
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
    public final void a(tpb tpbVar, tpb tpbVar2, int i) {
        y34 y34Var;
        String.valueOf(this.a);
        if (i == 1) {
            y34Var = new y34((byte) 0);
        } else {
            y34Var = new y34((byte) 3);
        }
        for (fm6 fm6Var = (fm6) tpbVar.f; fm6Var != null && fm6Var != tpbVar2; fm6Var = (fm6) fm6Var.f) {
            y34Var.b(fm6Var);
        }
        y34Var.g();
        fm6 fm6Var2 = (fm6) tpbVar.f;
        y34Var.f = fm6Var2;
        if (fm6Var2 != null) {
            fm6Var2.e = y34Var;
        }
        y34Var.e = tpbVar;
        tpbVar.f = y34Var;
        fm6 fm6Var3 = (fm6) tpbVar.b;
        y34Var.b = fm6Var3;
        if (((fm6) y34Var.f) == null) {
            fm6Var3.d = y34Var;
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
    public final int d(uf3 uf3Var, uf3 uf3Var2) {
        if (uf3Var.d || uf3Var2.c) {
            int i = uf3Var2.h;
            if (i % 3 != 0 && (uf3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (uf3Var.g >= 2 && uf3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public kx(char c) {
        this.a = c;
    }
}
