package defpackage;
public abstract class eye {
    public static void a(bsb bsbVar, bsb bsbVar2, int i) {
        if (bsbVar != null && bsbVar2 != null && bsbVar != bsbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(bsbVar.g);
            jn6 jn6Var = (jn6) bsbVar2.f;
            for (jn6 jn6Var2 = (jn6) bsbVar.f; jn6Var2 != jn6Var; jn6Var2 = (jn6) jn6Var2.f) {
                sb.append(((bsb) jn6Var2).g);
                jn6Var2.g();
            }
            bsbVar.g = sb.toString();
        }
    }

    public static void b(jn6 jn6Var, jn6 jn6Var2) {
        bsb bsbVar = null;
        bsb bsbVar2 = null;
        int i = 0;
        while (jn6Var != null) {
            if (jn6Var instanceof bsb) {
                bsbVar2 = (bsb) jn6Var;
                if (bsbVar == null) {
                    bsbVar = bsbVar2;
                }
                i = bsbVar2.g.length() + i;
            } else {
                a(bsbVar, bsbVar2, i);
                bsbVar = null;
                bsbVar2 = null;
                i = 0;
            }
            if (jn6Var == jn6Var2) {
                break;
            }
            jn6Var = (jn6) jn6Var.f;
        }
        a(bsbVar, bsbVar2, i);
    }
}
