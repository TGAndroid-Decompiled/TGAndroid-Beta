package defpackage;
public final class rdb implements ml4 {
    public final jeb a;

    public rdb(jeb jebVar) {
        this.a = jebVar;
    }

    @Override
    public final void setInvert(float f) {
        boolean z;
        jeb jebVar = this.a;
        ieb iebVar = jebVar.n;
        int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
        boolean z2 = false;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        gl.k3(iebVar, z);
        ieb iebVar2 = jebVar.n;
        if (i > 0) {
            z2 = true;
        }
        gl.n3(iebVar2, z2);
    }

    @Override
    public final void invalidate() {
    }
}
