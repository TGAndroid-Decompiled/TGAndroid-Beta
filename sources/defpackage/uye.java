package defpackage;
public abstract class uye {
    public static void a(zsb zsbVar, zsb zsbVar2, int i) {
        if (zsbVar != null && zsbVar2 != null && zsbVar != zsbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(zsbVar.g);
            uo6 uo6Var = (uo6) zsbVar2.f;
            for (uo6 uo6Var2 = (uo6) zsbVar.f; uo6Var2 != uo6Var; uo6Var2 = (uo6) uo6Var2.f) {
                sb.append(((zsb) uo6Var2).g);
                uo6Var2.g();
            }
            zsbVar.g = sb.toString();
        }
    }

    public static void b(uo6 uo6Var, uo6 uo6Var2) {
        zsb zsbVar = null;
        zsb zsbVar2 = null;
        int i = 0;
        while (uo6Var != null) {
            if (uo6Var instanceof zsb) {
                zsbVar2 = (zsb) uo6Var;
                if (zsbVar == null) {
                    zsbVar = zsbVar2;
                }
                i = zsbVar2.g.length() + i;
            } else {
                a(zsbVar, zsbVar2, i);
                zsbVar = null;
                zsbVar2 = null;
                i = 0;
            }
            if (uo6Var == uo6Var2) {
                break;
            }
            uo6Var = (uo6) uo6Var.f;
        }
        a(zsbVar, zsbVar2, i);
    }
}
