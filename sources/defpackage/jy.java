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
    public final void a(yub yubVar, yub yubVar2, int i) {
        q54 q54Var;
        String.valueOf(this.a);
        if (i == 1) {
            q54Var = new q54((byte) 0);
        } else {
            q54Var = new q54((byte) 3);
        }
        for (up6 up6Var = (up6) yubVar.f; up6Var != null && up6Var != yubVar2; up6Var = (up6) up6Var.f) {
            q54Var.b(up6Var);
        }
        q54Var.g();
        up6 up6Var2 = (up6) yubVar.f;
        q54Var.f = up6Var2;
        if (up6Var2 != null) {
            up6Var2.e = q54Var;
        }
        q54Var.e = yubVar;
        yubVar.f = q54Var;
        up6 up6Var3 = (up6) yubVar.b;
        q54Var.b = up6Var3;
        if (((up6) q54Var.f) == null) {
            up6Var3.d = q54Var;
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
