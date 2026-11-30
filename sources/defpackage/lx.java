package defpackage;
public final class lx implements bf3 {
    public final char a;

    public lx(byte b) {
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
    public final void a(nob nobVar, nob nobVar2, int i) {
        b34 b34Var;
        String.valueOf(this.a);
        if (i == 1) {
            b34Var = new b34((byte) 0);
        } else {
            b34Var = new b34((byte) 3);
        }
        for (hl6 hl6Var = (hl6) nobVar.f; hl6Var != null && hl6Var != nobVar2; hl6Var = (hl6) hl6Var.f) {
            b34Var.b(hl6Var);
        }
        b34Var.g();
        hl6 hl6Var2 = (hl6) nobVar.f;
        b34Var.f = hl6Var2;
        if (hl6Var2 != null) {
            hl6Var2.e = b34Var;
        }
        b34Var.e = nobVar;
        nobVar.f = b34Var;
        hl6 hl6Var3 = (hl6) nobVar.b;
        b34Var.b = hl6Var3;
        if (((hl6) b34Var.f) == null) {
            hl6Var3.d = b34Var;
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
    public final int d(af3 af3Var, af3 af3Var2) {
        if (af3Var.d || af3Var2.c) {
            int i = af3Var2.h;
            if (i % 3 != 0 && (af3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (af3Var.g >= 2 && af3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public lx(char c) {
        this.a = c;
    }
}
