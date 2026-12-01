package defpackage;
public abstract class pve {
    public static void a(tpb tpbVar, tpb tpbVar2, int i) {
        if (tpbVar != null && tpbVar2 != null && tpbVar != tpbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(tpbVar.g);
            fm6 fm6Var = (fm6) tpbVar2.f;
            for (fm6 fm6Var2 = (fm6) tpbVar.f; fm6Var2 != fm6Var; fm6Var2 = (fm6) fm6Var2.f) {
                sb.append(((tpb) fm6Var2).g);
                fm6Var2.g();
            }
            tpbVar.g = sb.toString();
        }
    }

    public static void b(fm6 fm6Var, fm6 fm6Var2) {
        tpb tpbVar = null;
        tpb tpbVar2 = null;
        int i = 0;
        while (fm6Var != null) {
            if (fm6Var instanceof tpb) {
                tpbVar2 = (tpb) fm6Var;
                if (tpbVar == null) {
                    tpbVar = tpbVar2;
                }
                i = tpbVar2.g.length() + i;
            } else {
                a(tpbVar, tpbVar2, i);
                tpbVar = null;
                tpbVar2 = null;
                i = 0;
            }
            if (fm6Var == fm6Var2) {
                break;
            }
            fm6Var = (fm6) fm6Var.f;
        }
        a(tpbVar, tpbVar2, i);
    }
}
