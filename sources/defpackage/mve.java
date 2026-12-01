package defpackage;
public abstract class mve {
    public static void a(qpb qpbVar, qpb qpbVar2, int i) {
        if (qpbVar != null && qpbVar2 != null && qpbVar != qpbVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(qpbVar.g);
            em6 em6Var = (em6) qpbVar2.f;
            for (em6 em6Var2 = (em6) qpbVar.f; em6Var2 != em6Var; em6Var2 = (em6) em6Var2.f) {
                sb.append(((qpb) em6Var2).g);
                em6Var2.g();
            }
            qpbVar.g = sb.toString();
        }
    }

    public static void b(em6 em6Var, em6 em6Var2) {
        qpb qpbVar = null;
        qpb qpbVar2 = null;
        int i = 0;
        while (em6Var != null) {
            if (em6Var instanceof qpb) {
                qpbVar2 = (qpb) em6Var;
                if (qpbVar == null) {
                    qpbVar = qpbVar2;
                }
                i = qpbVar2.g.length() + i;
            } else {
                a(qpbVar, qpbVar2, i);
                qpbVar = null;
                qpbVar2 = null;
                i = 0;
            }
            if (em6Var == em6Var2) {
                break;
            }
            em6Var = (em6) em6Var.f;
        }
        a(qpbVar, qpbVar2, i);
    }
}
