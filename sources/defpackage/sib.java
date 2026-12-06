package defpackage;
public final class sib implements tn4 {
    public final kjb a;

    public sib(kjb kjbVar) {
        this.a = kjbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        kjb kjbVar = this.a;
        jjb jjbVar = kjbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        ul.l3(jjbVar, z);
        jjb jjbVar2 = kjbVar.n;
        if (i > 0) {
            z2 = true;
        }
        ul.o3(jjbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
