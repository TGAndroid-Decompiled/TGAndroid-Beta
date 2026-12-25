package defpackage;
public abstract class vcf {
    public static void a(u3c u3cVar, u3c u3cVar2, int i) {
        if (u3cVar != null && u3cVar2 != null && u3cVar != u3cVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(u3cVar.g);
            iw6 iw6Var = (iw6) u3cVar2.f;
            for (iw6 iw6Var2 = (iw6) u3cVar.f; iw6Var2 != iw6Var; iw6Var2 = (iw6) iw6Var2.f) {
                sb.append(((u3c) iw6Var2).g);
                iw6Var2.g();
            }
            u3cVar.g = sb.toString();
        }
    }

    public static void b(iw6 iw6Var, iw6 iw6Var2) {
        u3c u3cVar = null;
        u3c u3cVar2 = null;
        int i = 0;
        while (iw6Var != null) {
            if (iw6Var instanceof u3c) {
                u3cVar2 = (u3c) iw6Var;
                if (u3cVar == null) {
                    u3cVar = u3cVar2;
                }
                i = u3cVar2.g.length() + i;
            } else {
                a(u3cVar, u3cVar2, i);
                u3cVar = null;
                u3cVar2 = null;
                i = 0;
            }
            if (iw6Var == iw6Var2) {
                break;
            }
            iw6Var = (iw6) iw6Var.f;
        }
        a(u3cVar, u3cVar2, i);
    }
}
