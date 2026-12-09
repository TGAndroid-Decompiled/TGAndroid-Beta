package defpackage;
public abstract class dze {
    public static void a(etb etbVar, etb etbVar2, int i) {
        if (etbVar != null && etbVar2 != null && etbVar != etbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(etbVar.g);
            vo6 vo6Var = (vo6) etbVar2.f;
            for (vo6 vo6Var2 = (vo6) etbVar.f; vo6Var2 != vo6Var; vo6Var2 = (vo6) vo6Var2.f) {
                sb.append(((etb) vo6Var2).g);
                vo6Var2.g();
            }
            etbVar.g = sb.toString();
        }
    }

    public static void b(vo6 vo6Var, vo6 vo6Var2) {
        etb etbVar = null;
        etb etbVar2 = null;
        int i = 0;
        while (vo6Var != null) {
            if (vo6Var instanceof etb) {
                etbVar2 = (etb) vo6Var;
                if (etbVar == null) {
                    etbVar = etbVar2;
                }
                i = etbVar2.g.length() + i;
            } else {
                a(etbVar, etbVar2, i);
                etbVar = null;
                etbVar2 = null;
                i = 0;
            }
            if (vo6Var == vo6Var2) {
                break;
            }
            vo6Var = (vo6) vo6Var.f;
        }
        a(etbVar, etbVar2, i);
    }
}
