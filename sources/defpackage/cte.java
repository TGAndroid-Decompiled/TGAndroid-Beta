package defpackage;
public abstract class cte {
    public static void a(rnb rnbVar, rnb rnbVar2, int i) {
        if (rnbVar != null && rnbVar2 != null && rnbVar != rnbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(rnbVar.g);
            yk6 yk6Var = (yk6) rnbVar2.f;
            for (yk6 yk6Var2 = (yk6) rnbVar.f; yk6Var2 != yk6Var; yk6Var2 = (yk6) yk6Var2.f) {
                sb.append(((rnb) yk6Var2).g);
                yk6Var2.g();
            }
            rnbVar.g = sb.toString();
        }
    }

    public static void b(yk6 yk6Var, yk6 yk6Var2) {
        rnb rnbVar = null;
        rnb rnbVar2 = null;
        int i = 0;
        while (yk6Var != null) {
            if (yk6Var instanceof rnb) {
                rnbVar2 = (rnb) yk6Var;
                if (rnbVar == null) {
                    rnbVar = rnbVar2;
                }
                i = rnbVar2.g.length() + i;
            } else {
                a(rnbVar, rnbVar2, i);
                rnbVar = null;
                rnbVar2 = null;
                i = 0;
            }
            if (yk6Var == yk6Var2) {
                break;
            }
            yk6Var = (yk6) yk6Var.f;
        }
        a(rnbVar, rnbVar2, i);
    }
}
