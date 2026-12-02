package defpackage;
public final class lbc implements osa {
    public int a;
    public boolean b;
    public final mbc c;

    public lbc(mbc mbcVar) {
        this.c = mbcVar;
    }

    @Override
    public final void M(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > ol.M(20.0f)) {
                mbc mbcVar = this.c;
                if (!mbcVar.r0) {
                    mbcVar.y0.p0 = false;
                    mbcVar.r0 = true;
                }
            }
        }
    }
}
