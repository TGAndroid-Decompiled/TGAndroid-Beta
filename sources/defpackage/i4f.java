package defpackage;
public abstract class i4f {
    public static void a(exb exbVar, exb exbVar2, int i) {
        if (exbVar != null && exbVar2 != null && exbVar != exbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(exbVar.g);
            jq6 jq6Var = (jq6) exbVar2.f;
            for (jq6 jq6Var2 = (jq6) exbVar.f; jq6Var2 != jq6Var; jq6Var2 = (jq6) jq6Var2.f) {
                sb.append(((exb) jq6Var2).g);
                jq6Var2.g();
            }
            exbVar.g = sb.toString();
        }
    }

    public static void b(jq6 jq6Var, jq6 jq6Var2) {
        exb exbVar = null;
        exb exbVar2 = null;
        int i = 0;
        while (jq6Var != null) {
            if (jq6Var instanceof exb) {
                exbVar2 = (exb) jq6Var;
                if (exbVar == null) {
                    exbVar = exbVar2;
                }
                i = exbVar2.g.length() + i;
            } else {
                a(exbVar, exbVar2, i);
                exbVar = null;
                exbVar2 = null;
                i = 0;
            }
            if (jq6Var == jq6Var2) {
                break;
            }
            jq6Var = (jq6) jq6Var.f;
        }
        a(exbVar, exbVar2, i);
    }
}
