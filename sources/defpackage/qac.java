package defpackage;
public final class qac {
    public final zac a;
    public final cbc b;

    public qac(cbc cbcVar, zac zacVar) {
        this.b = cbcVar;
        this.a = zacVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        cbc cbcVar = this.b;
        sac sacVar = cbcVar.n;
        if (z) {
            yb9 adapter = sacVar.getAdapter();
            x9b x9bVar = cbcVar.w;
            if (adapter != x9bVar) {
                sacVar.setAdapter(x9bVar);
            } else {
                return;
            }
        } else {
            yb9 adapter2 = sacVar.getAdapter();
            bbc bbcVar = cbcVar.s;
            if (adapter2 != bbcVar) {
                sacVar.setAdapter(bbcVar);
            } else {
                return;
            }
        }
        if (sacVar.getAdapter().b() > 0) {
            cbcVar.r.h1(0, gl.M(58.0f) + (-sacVar.getPaddingTop()) + cbcVar.F, false);
        }
    }
}
