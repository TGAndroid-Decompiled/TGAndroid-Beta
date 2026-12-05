package defpackage;
public final class uja extends wja {
    public final byte f;
    public final tja g;
    public final xja h;

    public uja(xja xjaVar, tja tjaVar, byte b) {
        this.f = b;
        this.h = xjaVar;
        this.g = tjaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        xja xjaVar = this.h;
        switch (b) {
            case 0:
                oja ojaVar = xjaVar.h;
                float f = ojaVar.i;
                float f2 = ojaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                oja ojaVar2 = xjaVar.h;
                float f3 = ojaVar2.d;
                float f4 = ojaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        tja tjaVar = this.g;
        xja xjaVar = this.h;
        switch (b) {
            case 0:
                oja ojaVar = xjaVar.h;
                ojaVar.i = f;
                ojaVar.j = f2;
                this.d = f;
                this.e = f2;
                tjaVar.a();
                return;
            default:
                oja ojaVar2 = xjaVar.h;
                ojaVar2.d = f;
                ojaVar2.e = f2;
                this.d = f;
                this.e = f2;
                tjaVar.a();
                return;
        }
    }
}
