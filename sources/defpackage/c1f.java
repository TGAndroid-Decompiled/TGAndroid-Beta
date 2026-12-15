package defpackage;
public abstract class c1f {
    public static void a(yub yubVar, yub yubVar2, int i) {
        if (yubVar != null && yubVar2 != null && yubVar != yubVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(yubVar.g);
            up6 up6Var = (up6) yubVar2.f;
            for (up6 up6Var2 = (up6) yubVar.f; up6Var2 != up6Var; up6Var2 = (up6) up6Var2.f) {
                sb.append(((yub) up6Var2).g);
                up6Var2.g();
            }
            yubVar.g = sb.toString();
        }
    }

    public static void b(up6 up6Var, up6 up6Var2) {
        yub yubVar = null;
        yub yubVar2 = null;
        int i = 0;
        while (up6Var != null) {
            if (up6Var instanceof yub) {
                yubVar2 = (yub) up6Var;
                if (yubVar == null) {
                    yubVar = yubVar2;
                }
                i = yubVar2.g.length() + i;
            } else {
                a(yubVar, yubVar2, i);
                yubVar = null;
                yubVar2 = null;
                i = 0;
            }
            if (up6Var == up6Var2) {
                break;
            }
            up6Var = (up6) up6Var.f;
        }
        a(yubVar, yubVar2, i);
    }
}
