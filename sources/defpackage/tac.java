package defpackage;
public final class tac {
    public final cbc a;
    public final fbc b;

    public tac(fbc fbcVar, cbc cbcVar) {
        this.b = fbcVar;
        this.a = cbcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        fbc fbcVar = this.b;
        vac vacVar = fbcVar.n;
        if (z) {
            bc9 adapter = vacVar.getAdapter();
            aab aabVar = fbcVar.w;
            if (adapter != aabVar) {
                vacVar.setAdapter(aabVar);
            } else {
                return;
            }
        } else {
            bc9 adapter2 = vacVar.getAdapter();
            ebc ebcVar = fbcVar.s;
            if (adapter2 != ebcVar) {
                vacVar.setAdapter(ebcVar);
            } else {
                return;
            }
        }
        if (vacVar.getAdapter().b() > 0) {
            fbcVar.r.h1(0, gl.M(58.0f) + (-vacVar.getPaddingTop()) + fbcVar.F, false);
        }
    }
}
