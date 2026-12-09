package defpackage;
public final class bla extends dla {
    public final byte f;
    public final ala g;
    public final ela h;

    public bla(ela elaVar, ala alaVar, byte b) {
        this.f = b;
        this.h = elaVar;
        this.g = alaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        ela elaVar = this.h;
        switch (b) {
            case 0:
                uka ukaVar = elaVar.h;
                float f = ukaVar.i;
                float f2 = ukaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                uka ukaVar2 = elaVar.h;
                float f3 = ukaVar2.d;
                float f4 = ukaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        ala alaVar = this.g;
        ela elaVar = this.h;
        switch (b) {
            case 0:
                uka ukaVar = elaVar.h;
                ukaVar.i = f;
                ukaVar.j = f2;
                this.d = f;
                this.e = f2;
                alaVar.a();
                return;
            default:
                uka ukaVar2 = elaVar.h;
                ukaVar2.d = f;
                ukaVar2.e = f2;
                this.d = f;
                this.e = f2;
                alaVar.a();
                return;
        }
    }
}
