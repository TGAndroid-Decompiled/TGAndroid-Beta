package defpackage;
public abstract class a1f {
    public static void a(wub wubVar, wub wubVar2, int i) {
        if (wubVar != null && wubVar2 != null && wubVar != wubVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(wubVar.g);
            sp6 sp6Var = (sp6) wubVar2.f;
            for (sp6 sp6Var2 = (sp6) wubVar.f; sp6Var2 != sp6Var; sp6Var2 = (sp6) sp6Var2.f) {
                sb.append(((wub) sp6Var2).g);
                sp6Var2.g();
            }
            wubVar.g = sb.toString();
        }
    }

    public static void b(sp6 sp6Var, sp6 sp6Var2) {
        wub wubVar = null;
        wub wubVar2 = null;
        int i = 0;
        while (sp6Var != null) {
            if (sp6Var instanceof wub) {
                wubVar2 = (wub) sp6Var;
                if (wubVar == null) {
                    wubVar = wubVar2;
                }
                i = wubVar2.g.length() + i;
            } else {
                a(wubVar, wubVar2, i);
                wubVar = null;
                wubVar2 = null;
                i = 0;
            }
            if (sp6Var == sp6Var2) {
                break;
            }
            sp6Var = (sp6) sp6Var.f;
        }
        a(wubVar, wubVar2, i);
    }
}
