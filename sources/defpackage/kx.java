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
    public final void a(vpb vpbVar, vpb vpbVar2, int i) {
        x34 x34Var;
        String.valueOf(this.a);
        if (i == 1) {
            x34Var = new x34((byte) 0);
        } else {
            x34Var = new x34((byte) 3);
        }
        for (em6 em6Var = (em6) vpbVar.f; em6Var != null && em6Var != vpbVar2; em6Var = (em6) em6Var.f) {
            x34Var.b(em6Var);
        }
        x34Var.g();
        em6 em6Var2 = (em6) vpbVar.f;
        x34Var.f = em6Var2;
        if (em6Var2 != null) {
            em6Var2.e = x34Var;
        }
        x34Var.e = vpbVar;
        vpbVar.f = x34Var;
        em6 em6Var3 = (em6) vpbVar.b;
        x34Var.b = em6Var3;
        if (((em6) x34Var.f) == null) {
            em6Var3.d = x34Var;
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
