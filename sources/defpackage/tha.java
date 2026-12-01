package defpackage;
public final class tha extends vha {
    public final byte f;
    public final sha g;
    public final wha h;

    public tha(wha whaVar, sha shaVar, byte b) {
        this.f = b;
        this.h = whaVar;
        this.g = shaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        wha whaVar = this.h;
        switch (b) {
            case 0:
                nha nhaVar = whaVar.h;
                float f = nhaVar.i;
                float f2 = nhaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                nha nhaVar2 = whaVar.h;
                float f3 = nhaVar2.d;
                float f4 = nhaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        sha shaVar = this.g;
        wha whaVar = this.h;
        switch (b) {
            case 0:
                nha nhaVar = whaVar.h;
                nhaVar.i = f;
                nhaVar.j = f2;
                this.d = f;
                this.e = f2;
                shaVar.a();
                return;
            default:
                nha nhaVar2 = whaVar.h;
                nhaVar2.d = f;
                nhaVar2.e = f2;
                this.d = f;
                this.e = f2;
                shaVar.a();
                return;
        }
    }
}
