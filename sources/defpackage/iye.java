package defpackage;
public abstract class iye {
    public static void a(isb isbVar, isb isbVar2, int i) {
        if (isbVar != null && isbVar2 != null && isbVar != isbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(isbVar.g);
            pn6 pn6Var = (pn6) isbVar2.f;
            for (pn6 pn6Var2 = (pn6) isbVar.f; pn6Var2 != pn6Var; pn6Var2 = (pn6) pn6Var2.f) {
                sb.append(((isb) pn6Var2).g);
                pn6Var2.g();
            }
            isbVar.g = sb.toString();
        }
    }

    public static void b(pn6 pn6Var, pn6 pn6Var2) {
        isb isbVar = null;
        isb isbVar2 = null;
        int i = 0;
        while (pn6Var != null) {
            if (pn6Var instanceof isb) {
                isbVar2 = (isb) pn6Var;
                if (isbVar == null) {
                    isbVar = isbVar2;
                }
                i = isbVar2.g.length() + i;
            } else {
                a(isbVar, isbVar2, i);
                isbVar = null;
                isbVar2 = null;
                i = 0;
            }
            if (pn6Var == pn6Var2) {
                break;
            }
            pn6Var = (pn6) pn6Var.f;
        }
        a(isbVar, isbVar2, i);
    }
}
