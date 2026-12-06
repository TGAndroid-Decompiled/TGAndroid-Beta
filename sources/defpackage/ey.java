package defpackage;
public final class ey implements ug3 {
    public final char a;

    public ey(byte b) {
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
    public final void a(isb isbVar, isb isbVar2, int i) {
        x44 x44Var;
        String.valueOf(this.a);
        if (i == 1) {
            x44Var = new x44((byte) 0);
        } else {
            x44Var = new x44((byte) 3);
        }
        for (pn6 pn6Var = (pn6) isbVar.f; pn6Var != null && pn6Var != isbVar2; pn6Var = (pn6) pn6Var.f) {
            x44Var.b(pn6Var);
        }
        x44Var.g();
        pn6 pn6Var2 = (pn6) isbVar.f;
        x44Var.f = pn6Var2;
        if (pn6Var2 != null) {
            pn6Var2.e = x44Var;
        }
        x44Var.e = isbVar;
        isbVar.f = x44Var;
        pn6 pn6Var3 = (pn6) isbVar.b;
        x44Var.b = pn6Var3;
        if (((pn6) x44Var.f) == null) {
            pn6Var3.d = x44Var;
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
    public final int d(tg3 tg3Var, tg3 tg3Var2) {
        if (tg3Var.d || tg3Var2.c) {
            int i = tg3Var2.h;
            if (i % 3 != 0 && (tg3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (tg3Var.g >= 2 && tg3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public ey(char c) {
        this.a = c;
    }
}
