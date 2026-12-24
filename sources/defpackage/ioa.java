package defpackage;
public final class ioa extends koa {
    public final byte f;
    public final hoa g;
    public final loa h;

    public ioa(loa loaVar, hoa hoaVar, byte b) {
        this.f = b;
        this.h = loaVar;
        this.g = hoaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        loa loaVar = this.h;
        switch (b) {
            case 0:
                coa coaVar = loaVar.h;
                float f = coaVar.i;
                float f2 = coaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                coa coaVar2 = loaVar.h;
                float f3 = coaVar2.d;
                float f4 = coaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        hoa hoaVar = this.g;
        loa loaVar = this.h;
        switch (b) {
            case 0:
                coa coaVar = loaVar.h;
                coaVar.i = f;
                coaVar.j = f2;
                this.d = f;
                this.e = f2;
                hoaVar.a();
                return;
            default:
                coa coaVar2 = loaVar.h;
                coaVar2.d = f;
                coaVar2.e = f2;
                this.d = f;
                this.e = f2;
                hoaVar.a();
                return;
        }
    }
}
