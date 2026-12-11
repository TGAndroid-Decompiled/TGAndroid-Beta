package defpackage;
public final class uka extends wka {
    public final byte f;
    public final tka g;
    public final xka h;

    public uka(xka xkaVar, tka tkaVar, byte b) {
        this.f = b;
        this.h = xkaVar;
        this.g = tkaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        xka xkaVar = this.h;
        switch (b) {
            case 0:
                oka okaVar = xkaVar.h;
                float f = okaVar.i;
                float f2 = okaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                oka okaVar2 = xkaVar.h;
                float f3 = okaVar2.d;
                float f4 = okaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        tka tkaVar = this.g;
        xka xkaVar = this.h;
        switch (b) {
            case 0:
                oka okaVar = xkaVar.h;
                okaVar.i = f;
                okaVar.j = f2;
                this.d = f;
                this.e = f2;
                tkaVar.a();
                return;
            default:
                oka okaVar2 = xkaVar.h;
                okaVar2.d = f;
                okaVar2.e = f2;
                this.d = f;
                this.e = f2;
                tkaVar.a();
                return;
        }
    }
}
