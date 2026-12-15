package defpackage;
public final class clb implements no4 {
    public final ulb a;

    public clb(ulb ulbVar) {
        this.a = ulbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        ulb ulbVar = this.a;
        tlb tlbVar = ulbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        bm.m3(tlbVar, z);
        tlb tlbVar2 = ulbVar.n;
        if (i > 0) {
            z2 = true;
        }
        bm.p3(tlbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
