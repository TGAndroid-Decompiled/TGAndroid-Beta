package defpackage;
public abstract class qve {
    public static void a(vpb vpbVar, vpb vpbVar2, int i) {
        if (vpbVar != null && vpbVar2 != null && vpbVar != vpbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(vpbVar.g);
            em6 em6Var = (em6) vpbVar2.f;
            for (em6 em6Var2 = (em6) vpbVar.f; em6Var2 != em6Var; em6Var2 = (em6) em6Var2.f) {
                sb.append(((vpb) em6Var2).g);
                em6Var2.g();
            }
            vpbVar.g = sb.toString();
        }
    }

    public static void b(em6 em6Var, em6 em6Var2) {
        vpb vpbVar = null;
        vpb vpbVar2 = null;
        int i = 0;
        while (em6Var != null) {
            if (em6Var instanceof vpb) {
                vpbVar2 = (vpb) em6Var;
                if (vpbVar == null) {
                    vpbVar = vpbVar2;
                }
                i = vpbVar2.g.length() + i;
            } else {
                a(vpbVar, vpbVar2, i);
                vpbVar = null;
                vpbVar2 = null;
                i = 0;
            }
            if (em6Var == em6Var2) {
                break;
            }
            em6Var = (em6) em6Var.f;
        }
        a(vpbVar, vpbVar2, i);
    }
}
