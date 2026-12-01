package defpackage;
public final class aib implements vf3 {
    @Override
    public final void a(vpb vpbVar, vpb vpbVar2, int i) {
        em6 em6Var = new em6();
        for (em6 em6Var2 = (em6) vpbVar.f; em6Var2 != null && em6Var2 != vpbVar2; em6Var2 = (em6) em6Var2.f) {
            em6Var.b(em6Var2);
        }
        em6Var.g();
        em6 em6Var3 = (em6) vpbVar.f;
        em6Var.f = em6Var3;
        if (em6Var3 != null) {
            em6Var3.e = em6Var;
        }
        em6Var.e = vpbVar;
        vpbVar.f = em6Var;
        em6 em6Var4 = (em6) vpbVar.b;
        em6Var.b = em6Var4;
        if (((em6) em6Var.f) == null) {
            em6Var4.d = em6Var;
        }
    }

    @Override
    public final char b() {
        return '~';
    }

    @Override
    public final int c() {
        return 2;
    }

    @Override
    public final int d(uf3 uf3Var, uf3 uf3Var2) {
        if (uf3Var.g >= 2 && uf3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
