package defpackage;
public final class cgb implements pm4 {
    public final ugb a;

    public cgb(ugb ugbVar) {
        this.a = ugbVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        ugb ugbVar = this.a;
        tgb tgbVar = ugbVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        gl.k3(tgbVar, z);
        tgb tgbVar2 = ugbVar.n;
        if (i > 0) {
            z2 = true;
        }
        gl.n3(tgbVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
