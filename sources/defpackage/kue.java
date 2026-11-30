package defpackage;
public abstract class kue {
    public static void a(nob nobVar, nob nobVar2, int i) {
        if (nobVar != null && nobVar2 != null && nobVar != nobVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(nobVar.g);
            hl6 hl6Var = (hl6) nobVar2.f;
            for (hl6 hl6Var2 = (hl6) nobVar.f; hl6Var2 != hl6Var; hl6Var2 = (hl6) hl6Var2.f) {
                sb.append(((nob) hl6Var2).g);
                hl6Var2.g();
            }
            nobVar.g = sb.toString();
        }
    }

    public static void b(hl6 hl6Var, hl6 hl6Var2) {
        nob nobVar = null;
        nob nobVar2 = null;
        int i = 0;
        while (hl6Var != null) {
            if (hl6Var instanceof nob) {
                nobVar2 = (nob) hl6Var;
                if (nobVar == null) {
                    nobVar = nobVar2;
                }
                i = nobVar2.g.length() + i;
            } else {
                a(nobVar, nobVar2, i);
                nobVar = null;
                nobVar2 = null;
                i = 0;
            }
            if (hl6Var == hl6Var2) {
                break;
            }
            hl6Var = (hl6) hl6Var.f;
        }
        a(nobVar, nobVar2, i);
    }
}
