package defpackage;
public final class fnb implements mo4 {
    public final xnb a;

    public fnb(xnb xnbVar) {
        this.a = xnbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        xnb xnbVar = this.a;
        wnb wnbVar = xnbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        bm.n3(wnbVar, z);
        wnb wnbVar2 = xnbVar.n;
        if (i > 0) {
            z2 = true;
        }
        bm.q3(wnbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
