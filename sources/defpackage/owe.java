package defpackage;
public abstract class owe {
    public static void a(oqb oqbVar, oqb oqbVar2, int i) {
        if (oqbVar != null && oqbVar2 != null && oqbVar != oqbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(oqbVar.g);
            ym6 ym6Var = (ym6) oqbVar2.f;
            for (ym6 ym6Var2 = (ym6) oqbVar.f; ym6Var2 != ym6Var; ym6Var2 = (ym6) ym6Var2.f) {
                sb.append(((oqb) ym6Var2).g);
                ym6Var2.g();
            }
            oqbVar.g = sb.toString();
        }
    }

    public static void b(ym6 ym6Var, ym6 ym6Var2) {
        oqb oqbVar = null;
        oqb oqbVar2 = null;
        int i = 0;
        while (ym6Var != null) {
            if (ym6Var instanceof oqb) {
                oqbVar2 = (oqb) ym6Var;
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
            if (ym6Var == ym6Var2) {
                break;
            }
            ym6Var = (ym6) ym6Var.f;
        }
        a(oqbVar, oqbVar2, i);
    }
}
