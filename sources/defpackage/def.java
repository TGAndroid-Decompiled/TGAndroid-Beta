package defpackage;
public abstract class def {
    public static void a(a5c a5cVar, a5c a5cVar2, int i) {
        if (a5cVar != null && a5cVar2 != null && a5cVar != a5cVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(a5cVar.g);
            lw6 lw6Var = (lw6) a5cVar2.f;
            for (lw6 lw6Var2 = (lw6) a5cVar.f; lw6Var2 != lw6Var; lw6Var2 = (lw6) lw6Var2.f) {
                sb.append(((a5c) lw6Var2).g);
                lw6Var2.g();
            }
            a5cVar.g = sb.toString();
        }
    }

    public static void b(lw6 lw6Var, lw6 lw6Var2) {
        a5c a5cVar = null;
        a5c a5cVar2 = null;
        int i = 0;
        while (lw6Var != null) {
            if (lw6Var instanceof a5c) {
                a5cVar2 = (a5c) lw6Var;
                if (a5cVar == null) {
                    a5cVar = a5cVar2;
                }
                i = a5cVar2.g.length() + i;
            } else {
                a(a5cVar, a5cVar2, i);
                a5cVar = null;
                a5cVar2 = null;
                i = 0;
            }
            if (lw6Var == lw6Var2) {
                break;
            }
            lw6Var = (lw6) lw6Var.f;
        }
        a(a5cVar, a5cVar2, i);
    }
}
