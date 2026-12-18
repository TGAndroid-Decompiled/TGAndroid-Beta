package defpackage;
public final class oy implements zj3 {
    public final char a;

    public oy(byte b) {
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
    public final void a(z2c z2cVar, z2c z2cVar2, int i) {
        j84 j84Var;
        String.valueOf(this.a);
        if (i == 1) {
            j84Var = new j84((byte) 0);
        } else {
            j84Var = new j84((byte) 3);
        }
        for (bv6 bv6Var = (bv6) z2cVar.f; bv6Var != null && bv6Var != z2cVar2; bv6Var = (bv6) bv6Var.f) {
            j84Var.b(bv6Var);
        }
        j84Var.g();
        bv6 bv6Var2 = (bv6) z2cVar.f;
        j84Var.f = bv6Var2;
        if (bv6Var2 != null) {
            bv6Var2.e = j84Var;
        }
        j84Var.e = z2cVar;
        z2cVar.f = j84Var;
        bv6 bv6Var3 = (bv6) z2cVar.b;
        j84Var.b = bv6Var3;
        if (((bv6) j84Var.f) == null) {
            bv6Var3.d = j84Var;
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
    public final int d(yj3 yj3Var, yj3 yj3Var2) {
        if (yj3Var.d || yj3Var2.c) {
            int i = yj3Var2.h;
            if (i % 3 != 0 && (yj3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (yj3Var.g >= 2 && yj3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public oy(char c) {
        this.a = c;
    }
}
