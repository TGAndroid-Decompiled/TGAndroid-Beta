package defpackage;
public final class my implements yf3 {
    public final char a;

    public my(byte b) {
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
    public final void a(rnb rnbVar, rnb rnbVar2, int i) {
        u34 u34Var;
        String.valueOf(this.a);
        if (i == 1) {
            u34Var = new u34((byte) 0);
        } else {
            u34Var = new u34((byte) 3);
        }
        for (yk6 yk6Var = (yk6) rnbVar.f; yk6Var != null && yk6Var != rnbVar2; yk6Var = (yk6) yk6Var.f) {
            u34Var.b(yk6Var);
        }
        u34Var.g();
        yk6 yk6Var2 = (yk6) rnbVar.f;
        u34Var.f = yk6Var2;
        if (yk6Var2 != null) {
            yk6Var2.e = u34Var;
        }
        u34Var.e = rnbVar;
        rnbVar.f = u34Var;
        yk6 yk6Var3 = (yk6) rnbVar.b;
        u34Var.b = yk6Var3;
        if (((yk6) u34Var.f) == null) {
            yk6Var3.d = u34Var;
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
    public final int d(xf3 xf3Var, xf3 xf3Var2) {
        if (xf3Var.d || xf3Var2.c) {
            int i = xf3Var2.h;
            if (i % 3 != 0 && (xf3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (xf3Var.g >= 2 && xf3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public my(char c) {
        this.a = c;
    }
}
