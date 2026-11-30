package defpackage;
public final class o9c {
    public final x9c a;
    public final aac b;

    public o9c(aac aacVar, x9c x9cVar) {
        this.b = aacVar;
        this.a = x9cVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        aac aacVar = this.b;
        q9c q9cVar = aacVar.n;
        if (z) {
            xa9 adapter = q9cVar.getAdapter();
            w8b w8bVar = aacVar.w;
            if (adapter != w8bVar) {
                q9cVar.setAdapter(w8bVar);
            } else {
                return;
            }
        } else {
            xa9 adapter2 = q9cVar.getAdapter();
            z9c z9cVar = aacVar.s;
            if (adapter2 != z9cVar) {
                q9cVar.setAdapter(z9cVar);
            } else {
                return;
            }
        }
        if (q9cVar.getAdapter().b() > 0) {
            aacVar.r.h1(0, hl.M(58.0f) + (-q9cVar.getPaddingTop()) + aacVar.F, false);
        }
    }
}
