package defpackage;
public final class ema extends gma {
    public final byte f;
    public final dma g;
    public final hma h;

    public ema(hma hmaVar, dma dmaVar, byte b) {
        this.f = b;
        this.h = hmaVar;
        this.g = dmaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        hma hmaVar = this.h;
        switch (b) {
            case 0:
                yla ylaVar = hmaVar.h;
                float f = ylaVar.i;
                float f2 = ylaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                yla ylaVar2 = hmaVar.h;
                float f3 = ylaVar2.d;
                float f4 = ylaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        dma dmaVar = this.g;
        hma hmaVar = this.h;
        switch (b) {
            case 0:
                yla ylaVar = hmaVar.h;
                ylaVar.i = f;
                ylaVar.j = f2;
                this.d = f;
                this.e = f2;
                dmaVar.a();
                return;
            default:
                yla ylaVar2 = hmaVar.h;
                ylaVar2.d = f;
                ylaVar2.e = f2;
                this.d = f;
                this.e = f2;
                dmaVar.a();
                return;
        }
    }
}
