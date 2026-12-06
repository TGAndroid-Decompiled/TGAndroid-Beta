package defpackage;
public final class jdc {
    public final sdc a;
    public final vdc b;

    public jdc(vdc vdcVar, sdc sdcVar) {
        this.b = vdcVar;
        this.a = sdcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        vdc vdcVar = this.b;
        ldc ldcVar = vdcVar.n;
        if (z) {
            ie9 adapter = ldcVar.getAdapter();
            pcb pcbVar = vdcVar.w;
            if (adapter != pcbVar) {
                ldcVar.setAdapter(pcbVar);
            } else {
                return;
            }
        } else {
            ie9 adapter2 = ldcVar.getAdapter();
            udc udcVar = vdcVar.s;
            if (adapter2 != udcVar) {
                ldcVar.setAdapter(udcVar);
            } else {
                return;
            }
        }
        if (ldcVar.getAdapter().b() > 0) {
            vdcVar.r.h1(0, ul.M(58.0f) + (-ldcVar.getPaddingTop()) + vdcVar.F, false);
        }
    }
}
