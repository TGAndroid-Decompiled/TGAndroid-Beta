package defpackage;

import j$.util.Objects;
public final class cv7 {
    public final dlc a;
    public final mlc b;
    public final llc c;
    public final dqc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public gx4 h;

    public cv7(dlc dlcVar, mlc mlcVar, llc llcVar) {
        boolean z;
        dqc dqcVar;
        this.a = dlcVar;
        this.b = mlcVar;
        this.c = llcVar;
        int i = dlcVar.b;
        gx4 gx4Var = dlcVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(gx4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(gx4Var.t)) {
            dqcVar = new dqc();
        } else {
            dqcVar = null;
        }
        this.d = dqcVar;
    }
}
