package defpackage;
public final class jy implements kh3 {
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
    public final void a(uub uubVar, uub uubVar2, int i) {
        p54 p54Var;
        String.valueOf(this.a);
        if (i == 1) {
            p54Var = new p54((byte) 0);
        } else {
            p54Var = new p54((byte) 3);
        }
        for (rp6 rp6Var = (rp6) uubVar.f; rp6Var != null && rp6Var != uubVar2; rp6Var = (rp6) rp6Var.f) {
            p54Var.b(rp6Var);
        }
        p54Var.g();
        rp6 rp6Var2 = (rp6) uubVar.f;
        p54Var.f = rp6Var2;
        if (rp6Var2 != null) {
            rp6Var2.e = p54Var;
        }
        p54Var.e = uubVar;
        uubVar.f = p54Var;
        rp6 rp6Var3 = (rp6) uubVar.b;
        p54Var.b = rp6Var3;
        if (((rp6) p54Var.f) == null) {
            rp6Var3.d = p54Var;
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
    public final int d(jh3 jh3Var, jh3 jh3Var2) {
        if (jh3Var.d || jh3Var2.c) {
            int i = jh3Var2.h;
            if (i % 3 != 0 && (jh3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (jh3Var.g >= 2 && jh3Var2.g >= 2) {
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
