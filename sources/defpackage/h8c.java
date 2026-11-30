package defpackage;
public final class h8c {
    public final q8c a;
    public final t8c b;

    public h8c(t8c t8cVar, q8c q8cVar) {
        this.b = t8cVar;
        this.a = q8cVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        t8c t8cVar = this.b;
        j8c j8cVar = t8cVar.n;
        if (z) {
            r99 adapter = j8cVar.getAdapter();
            p7b p7bVar = t8cVar.w;
            if (adapter != p7bVar) {
                j8cVar.setAdapter(p7bVar);
            } else {
                return;
            }
        } else {
            r99 adapter2 = j8cVar.getAdapter();
            s8c s8cVar = t8cVar.s;
            if (adapter2 != s8cVar) {
                j8cVar.setAdapter(s8cVar);
            } else {
                return;
            }
        }
        if (j8cVar.getAdapter().b() > 0) {
            t8cVar.r.h1(0, gl.M(58.0f) + (-j8cVar.getPaddingTop()) + t8cVar.F, false);
        }
    }
}
