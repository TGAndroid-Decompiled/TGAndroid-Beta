package defpackage;
public final class fka extends hka {
    public final byte f;
    public final eka g;
    public final ika h;

    public fka(ika ikaVar, eka ekaVar, byte b) {
        this.f = b;
        this.h = ikaVar;
        this.g = ekaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        ika ikaVar = this.h;
        switch (b) {
            case 0:
                zja zjaVar = ikaVar.h;
                float f = zjaVar.i;
                float f2 = zjaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                zja zjaVar2 = ikaVar.h;
                float f3 = zjaVar2.d;
                float f4 = zjaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        eka ekaVar = this.g;
        ika ikaVar = this.h;
        switch (b) {
            case 0:
                zja zjaVar = ikaVar.h;
                zjaVar.i = f;
                zjaVar.j = f2;
                this.d = f;
                this.e = f2;
                ekaVar.a();
                return;
            default:
                zja zjaVar2 = ikaVar.h;
                zjaVar2.d = f;
                zjaVar2.e = f2;
                this.d = f;
                this.e = f2;
                ekaVar.a();
                return;
        }
    }
}
