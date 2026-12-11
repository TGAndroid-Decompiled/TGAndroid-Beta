package defpackage;
public final class jjb implements xn4 {
    public final bkb a;

    public jjb(bkb bkbVar) {
        this.a = bkbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        bkb bkbVar = this.a;
        akb akbVar = bkbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        am.m3(akbVar, z);
        akb akbVar2 = bkbVar.n;
        if (i > 0) {
            z2 = true;
        }
        am.p3(akbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
