package defpackage;
public abstract class nwe {
    public static void a(nqb nqbVar, nqb nqbVar2, int i) {
        if (nqbVar != null && nqbVar2 != null && nqbVar != nqbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(nqbVar.g);
            xm6 xm6Var = (xm6) nqbVar2.f;
            for (xm6 xm6Var2 = (xm6) nqbVar.f; xm6Var2 != xm6Var; xm6Var2 = (xm6) xm6Var2.f) {
                sb.append(((nqb) xm6Var2).g);
                xm6Var2.g();
            }
            nqbVar.g = sb.toString();
        }
    }

    public static void b(xm6 xm6Var, xm6 xm6Var2) {
        nqb nqbVar = null;
        nqb nqbVar2 = null;
        int i = 0;
        while (xm6Var != null) {
            if (xm6Var instanceof nqb) {
                nqbVar2 = (nqb) xm6Var;
                if (nqbVar == null) {
                    nqbVar = nqbVar2;
                }
                i = nqbVar2.g.length() + i;
            } else {
                a(nqbVar, nqbVar2, i);
                nqbVar = null;
                nqbVar2 = null;
                i = 0;
            }
            if (xm6Var == xm6Var2) {
                break;
            }
            xm6Var = (xm6) xm6Var.f;
        }
        a(nqbVar, nqbVar2, i);
    }
}
