package defpackage;
public abstract class l1g {
    public static final lv2 a = new lv2("UNDEFINED", (byte) 3);
    public static final lv2 b = new lv2("REUSABLE_CLAIMED", (byte) 3);

    public static final void a(uy2 uy2Var, Object obj) {
        Object ur2Var;
        a4f a4fVar;
        if (uy2Var instanceof ns3) {
            ns3 ns3Var = (ns3) uy2Var;
            kz2 kz2Var = ns3Var.d;
            vy2 vy2Var = ns3Var.e;
            Throwable a2 = jm9.a(obj);
            if (a2 == null) {
                ur2Var = obj;
            } else {
                ur2Var = new ur2(a2, false);
            }
            if (kz2Var.e(vy2Var.getContext())) {
                ns3Var.f = ur2Var;
                ns3Var.c = 1;
                kz2Var.d(vy2Var.getContext(), ns3Var);
                return;
            }
            f84 a3 = eme.a();
            if (a3.c >= 4294967296L) {
                ns3Var.f = ur2Var;
                ns3Var.c = 1;
                vt vtVar = a3.e;
                if (vtVar == null) {
                    vtVar = new vt();
                    a3.e = vtVar;
                }
                vtVar.addLast(ns3Var);
                return;
            }
            a3.j(true);
            try {
                h26 h26Var = (h26) vy2Var.getContext().get(gn7.b);
                if (h26Var != null && !h26Var.isActive()) {
                    ns3Var.resumeWith(gwh.a(h26Var.getCancellationException()));
                } else {
                    Object obj2 = ns3Var.h;
                    hz2 context = vy2Var.getContext();
                    Object c = wfg.c(context, obj2);
                    if (c != wfg.a) {
                        a4fVar = xdh.c(vy2Var, context, c);
                    } else {
                        a4fVar = null;
                    }
                    vy2Var.resumeWith(obj);
                    if (a4fVar == null || a4fVar.S()) {
                        wfg.a(context, c);
                    }
                }
                do {
                } while (a3.m());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        uy2Var.resumeWith(obj);
    }
}
