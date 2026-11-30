package defpackage;
public abstract class pse {
    public static void a(fnb fnbVar, fnb fnbVar2, int i) {
        if (fnbVar != null && fnbVar2 != null && fnbVar != fnbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(fnbVar.g);
            dk6 dk6Var = (dk6) fnbVar2.f;
            for (dk6 dk6Var2 = (dk6) fnbVar.f; dk6Var2 != dk6Var; dk6Var2 = (dk6) dk6Var2.f) {
                sb.append(((fnb) dk6Var2).g);
                dk6Var2.g();
            }
            fnbVar.g = sb.toString();
        }
    }

    public static void b(dk6 dk6Var, dk6 dk6Var2) {
        fnb fnbVar = null;
        fnb fnbVar2 = null;
        int i = 0;
        while (dk6Var != null) {
            if (dk6Var instanceof fnb) {
                fnbVar2 = (fnb) dk6Var;
                if (fnbVar == null) {
                    fnbVar = fnbVar2;
                }
                i = fnbVar2.g.length() + i;
            } else {
                a(fnbVar, fnbVar2, i);
                fnbVar = null;
                fnbVar2 = null;
                i = 0;
            }
            if (dk6Var == dk6Var2) {
                break;
            }
            dk6Var = (dk6) dk6Var.f;
        }
        a(fnbVar, fnbVar2, i);
    }
}
