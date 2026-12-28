package defpackage;
public final class gla extends ila {
    public final byte f;
    public final fla g;
    public final jla h;

    public gla(jla jlaVar, fla flaVar, byte b) {
        this.f = b;
        this.h = jlaVar;
        this.g = flaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        jla jlaVar = this.h;
        switch (b) {
            case 0:
                ala alaVar = jlaVar.h;
                float f = alaVar.i;
                float f2 = alaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                ala alaVar2 = jlaVar.h;
                float f3 = alaVar2.d;
                float f4 = alaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        fla flaVar = this.g;
        jla jlaVar = this.h;
        switch (b) {
            case 0:
                ala alaVar = jlaVar.h;
                alaVar.i = f;
                alaVar.j = f2;
                this.d = f;
                this.e = f2;
                flaVar.a();
                return;
            default:
                ala alaVar2 = jlaVar.h;
                alaVar2.d = f;
                alaVar2.e = f2;
                this.d = f;
                this.e = f2;
                flaVar.a();
                return;
        }
    }
}
