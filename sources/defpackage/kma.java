package defpackage;
public final class kma extends mma {
    public final byte f;
    public final jma g;
    public final nma h;

    public kma(nma nmaVar, jma jmaVar, byte b) {
        this.f = b;
        this.h = nmaVar;
        this.g = jmaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        nma nmaVar = this.h;
        switch (b) {
            case 0:
                ema emaVar = nmaVar.h;
                float f = emaVar.i;
                float f2 = emaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                ema emaVar2 = nmaVar.h;
                float f3 = emaVar2.d;
                float f4 = emaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        jma jmaVar = this.g;
        nma nmaVar = this.h;
        switch (b) {
            case 0:
                ema emaVar = nmaVar.h;
                emaVar.i = f;
                emaVar.j = f2;
                this.d = f;
                this.e = f2;
                jmaVar.a();
                return;
            default:
                ema emaVar2 = nmaVar.h;
                emaVar2.d = f;
                emaVar2.e = f2;
                this.d = f;
                this.e = f2;
                jmaVar.a();
                return;
        }
    }
}
