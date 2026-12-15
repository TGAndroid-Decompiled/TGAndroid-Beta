package defpackage;
public final class hma extends jma {
    public final byte f;
    public final gma g;
    public final kma h;

    public hma(kma kmaVar, gma gmaVar, byte b) {
        this.f = b;
        this.h = kmaVar;
        this.g = gmaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        kma kmaVar = this.h;
        switch (b) {
            case 0:
                bma bmaVar = kmaVar.h;
                float f = bmaVar.i;
                float f2 = bmaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                bma bmaVar2 = kmaVar.h;
                float f3 = bmaVar2.d;
                float f4 = bmaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        gma gmaVar = this.g;
        kma kmaVar = this.h;
        switch (b) {
            case 0:
                bma bmaVar = kmaVar.h;
                bmaVar.i = f;
                bmaVar.j = f2;
                this.d = f;
                this.e = f2;
                gmaVar.a();
                return;
            default:
                bma bmaVar2 = kmaVar.h;
                bmaVar2.d = f;
                bmaVar2.e = f2;
                this.d = f;
                this.e = f2;
                gmaVar.a();
                return;
        }
    }
}
