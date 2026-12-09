package defpackage;
public final class jy implements zg3 {
    public final char a;

    public jy(byte b) {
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
    public final void a(etb etbVar, etb etbVar2, int i) {
        b54 b54Var;
        String.valueOf(this.a);
        if (i == 1) {
            b54Var = new b54((byte) 0);
        } else {
            b54Var = new b54((byte) 3);
        }
        for (vo6 vo6Var = (vo6) etbVar.f; vo6Var != null && vo6Var != etbVar2; vo6Var = (vo6) vo6Var.f) {
            b54Var.b(vo6Var);
        }
        b54Var.g();
        vo6 vo6Var2 = (vo6) etbVar.f;
        b54Var.f = vo6Var2;
        if (vo6Var2 != null) {
            vo6Var2.e = b54Var;
        }
        b54Var.e = etbVar;
        etbVar.f = b54Var;
        vo6 vo6Var3 = (vo6) etbVar.b;
        b54Var.b = vo6Var3;
        if (((vo6) b54Var.f) == null) {
            vo6Var3.d = b54Var;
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
    public final int d(yg3 yg3Var, yg3 yg3Var2) {
        if (yg3Var.d || yg3Var2.c) {
            int i = yg3Var2.h;
            if (i % 3 != 0 && (yg3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (yg3Var.g >= 2 && yg3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public jy(char c) {
        this.a = c;
    }
}
