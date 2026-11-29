package defpackage;
public final class sfa extends ufa {
    public final byte f;
    public final rfa g;
    public final vfa h;

    public sfa(vfa vfaVar, rfa rfaVar, byte b) {
        this.f = b;
        this.h = vfaVar;
        this.g = rfaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        vfa vfaVar = this.h;
        switch (b) {
            case 0:
                mfa mfaVar = vfaVar.h;
                float f = mfaVar.i;
                float f2 = mfaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                mfa mfaVar2 = vfaVar.h;
                float f3 = mfaVar2.d;
                float f4 = mfaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        rfa rfaVar = this.g;
        vfa vfaVar = this.h;
        switch (b) {
            case 0:
                mfa mfaVar = vfaVar.h;
                mfaVar.i = f;
                mfaVar.j = f2;
                this.d = f;
                this.e = f2;
                rfaVar.a();
                return;
            default:
                mfa mfaVar2 = vfaVar.h;
                mfaVar2.d = f;
                mfaVar2.e = f2;
                this.d = f;
                this.e = f2;
                rfaVar.a();
                return;
        }
    }
}
