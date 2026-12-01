package defpackage;
public final class dgb implements om4 {
    public final vgb a;

    public dgb(vgb vgbVar) {
        this.a = vgbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        vgb vgbVar = this.a;
        ugb ugbVar = vgbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        gl.k3(ugbVar, z);
        ugb ugbVar2 = vgbVar.n;
        if (i > 0) {
            z2 = true;
        }
        gl.n3(ugbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
