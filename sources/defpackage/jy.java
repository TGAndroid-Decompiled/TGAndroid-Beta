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
    public final void a(nub nubVar, nub nubVar2, int i) {
        n54 n54Var;
        String.valueOf(this.a);
        if (i == 1) {
            n54Var = new n54((byte) 0);
        } else {
            n54Var = new n54((byte) 3);
        }
        for (pp6 pp6Var = (pp6) nubVar.f; pp6Var != null && pp6Var != nubVar2; pp6Var = (pp6) pp6Var.f) {
            n54Var.b(pp6Var);
        }
        n54Var.g();
        pp6 pp6Var2 = (pp6) nubVar.f;
        n54Var.f = pp6Var2;
        if (pp6Var2 != null) {
            pp6Var2.e = n54Var;
        }
        n54Var.e = nubVar;
        nubVar.f = n54Var;
        pp6 pp6Var3 = (pp6) nubVar.b;
        n54Var.b = pp6Var3;
        if (((pp6) n54Var.f) == null) {
            pp6Var3.d = n54Var;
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
