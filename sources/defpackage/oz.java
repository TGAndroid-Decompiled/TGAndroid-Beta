package defpackage;
public final class oz implements cl3 {
    public final char a;

    public oz(byte b) {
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
    public final void a(u3c u3cVar, u3c u3cVar2, int i) {
        o94 o94Var;
        String.valueOf(this.a);
        if (i == 1) {
            o94Var = new o94((byte) 0);
        } else {
            o94Var = new o94((byte) 3);
        }
        for (iw6 iw6Var = (iw6) u3cVar.f; iw6Var != null && iw6Var != u3cVar2; iw6Var = (iw6) iw6Var.f) {
            o94Var.b(iw6Var);
        }
        o94Var.g();
        iw6 iw6Var2 = (iw6) u3cVar.f;
        o94Var.f = iw6Var2;
        if (iw6Var2 != null) {
            iw6Var2.e = o94Var;
        }
        o94Var.e = u3cVar;
        u3cVar.f = o94Var;
        iw6 iw6Var3 = (iw6) u3cVar.b;
        o94Var.b = iw6Var3;
        if (((iw6) o94Var.f) == null) {
            iw6Var3.d = o94Var;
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
    public final int d(bl3 bl3Var, bl3 bl3Var2) {
        if (bl3Var.d || bl3Var2.c) {
            int i = bl3Var2.h;
            if (i % 3 != 0 && (bl3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (bl3Var.g >= 2 && bl3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public oz(char c) {
        this.a = c;
    }
}
