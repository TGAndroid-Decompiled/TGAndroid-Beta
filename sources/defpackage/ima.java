package defpackage;
public final class ima extends kma {
    public final byte f;
    public final hma g;
    public final lma h;

    public ima(lma lmaVar, hma hmaVar, byte b) {
        this.f = b;
        this.h = lmaVar;
        this.g = hmaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        lma lmaVar = this.h;
        switch (b) {
            case 0:
                cma cmaVar = lmaVar.h;
                float f = cmaVar.i;
                float f2 = cmaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                cma cmaVar2 = lmaVar.h;
                float f3 = cmaVar2.d;
                float f4 = cmaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        hma hmaVar = this.g;
        lma lmaVar = this.h;
        switch (b) {
            case 0:
                cma cmaVar = lmaVar.h;
                cmaVar.i = f;
                cmaVar.j = f2;
                this.d = f;
                this.e = f2;
                hmaVar.a();
                return;
            default:
                cma cmaVar2 = lmaVar.h;
                cmaVar2.d = f;
                cmaVar2.e = f2;
                this.d = f;
                this.e = f2;
                hmaVar.a();
                return;
        }
    }
}
