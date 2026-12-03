package defpackage;
public abstract class nwe {
    public static void a(oqb oqbVar, oqb oqbVar2, int i) {
        if (oqbVar != null && oqbVar2 != null && oqbVar != oqbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(oqbVar.g);
            zm6 zm6Var = (zm6) oqbVar2.f;
            for (zm6 zm6Var2 = (zm6) oqbVar.f; zm6Var2 != zm6Var; zm6Var2 = (zm6) zm6Var2.f) {
                sb.append(((oqb) zm6Var2).g);
                zm6Var2.g();
            }
            oqbVar.g = sb.toString();
        }
    }

    public static void b(zm6 zm6Var, zm6 zm6Var2) {
        oqb oqbVar = null;
        oqb oqbVar2 = null;
        int i = 0;
        while (zm6Var != null) {
            if (zm6Var instanceof oqb) {
                oqbVar2 = (oqb) zm6Var;
                if (oqbVar == null) {
                    oqbVar = oqbVar2;
                }
                i = oqbVar2.g.length() + i;
            } else {
                a(oqbVar, oqbVar2, i);
                oqbVar = null;
                oqbVar2 = null;
                i = 0;
            }
            if (zm6Var == zm6Var2) {
                break;
            }
            zm6Var = (zm6) zm6Var.f;
        }
        a(oqbVar, oqbVar2, i);
    }
}
