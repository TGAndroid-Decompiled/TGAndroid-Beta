package defpackage;
public final class ck6 extends aq4 {
    public final byte f;

    public ck6(cvb cvbVar, byte b) {
        super(cvbVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cvb cvbVar = this.e;
                int e = cvbVar.e(i, i2, z);
                if (e == -1) {
                    return cvbVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final zub f(int i, zub zubVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, zubVar, z);
                zubVar.f = true;
                return zubVar;
            default:
                return super.f(i, zubVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                cvb cvbVar = this.e;
                int k = cvbVar.k(i, i2, z);
                if (k == -1) {
                    return cvbVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final bvb m(int i, bvb bvbVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, bvbVar, j);
                bvbVar.j = true;
                return bvbVar;
            default:
                return super.m(i, bvbVar, j);
        }
    }
}
