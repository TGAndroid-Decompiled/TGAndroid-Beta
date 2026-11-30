package defpackage;
public final class mfa extends ofa {
    public final byte f;
    public final lfa g;
    public final pfa h;

    public mfa(pfa pfaVar, lfa lfaVar, byte b) {
        this.f = b;
        this.h = pfaVar;
        this.g = lfaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        pfa pfaVar = this.h;
        switch (b) {
            case 0:
                gfa gfaVar = pfaVar.h;
                float f = gfaVar.i;
                float f2 = gfaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                gfa gfaVar2 = pfaVar.h;
                float f3 = gfaVar2.d;
                float f4 = gfaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        lfa lfaVar = this.g;
        pfa pfaVar = this.h;
        switch (b) {
            case 0:
                gfa gfaVar = pfaVar.h;
                gfaVar.i = f;
                gfaVar.j = f2;
                this.d = f;
                this.e = f2;
                lfaVar.a();
                return;
            default:
                gfa gfaVar2 = pfaVar.h;
                gfaVar2.d = f;
                gfaVar2.e = f2;
                this.d = f;
                this.e = f2;
                lfaVar.a();
                return;
        }
    }
}
