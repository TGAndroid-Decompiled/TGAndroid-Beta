package defpackage;
public final class qva extends sva {
    public final byte f;
    public final pva g;
    public final tva h;

    public qva(tva tvaVar, pva pvaVar, byte b) {
        this.f = b;
        this.h = tvaVar;
        this.g = pvaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        tva tvaVar = this.h;
        switch (b) {
            case 0:
                kva kvaVar = tvaVar.h;
                float f = kvaVar.i;
                float f2 = kvaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                kva kvaVar2 = tvaVar.h;
                float f3 = kvaVar2.d;
                float f4 = kvaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        pva pvaVar = this.g;
        tva tvaVar = this.h;
        switch (b) {
            case 0:
                kva kvaVar = tvaVar.h;
                kvaVar.i = f;
                kvaVar.j = f2;
                this.d = f;
                this.e = f2;
                pvaVar.a();
                return;
            default:
                kva kvaVar2 = tvaVar.h;
                kvaVar2.d = f;
                kvaVar2.e = f2;
                this.d = f;
                this.e = f2;
                pvaVar.a();
                return;
        }
    }
}
