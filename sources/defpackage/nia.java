package defpackage;
public final class nia extends pia {
    public final byte f;
    public final mia g;
    public final qia h;

    public nia(qia qiaVar, mia miaVar, byte b) {
        this.f = b;
        this.h = qiaVar;
        this.g = miaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        qia qiaVar = this.h;
        switch (b) {
            case 0:
                hia hiaVar = qiaVar.h;
                float f = hiaVar.i;
                float f2 = hiaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                hia hiaVar2 = qiaVar.h;
                float f3 = hiaVar2.d;
                float f4 = hiaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        mia miaVar = this.g;
        qia qiaVar = this.h;
        switch (b) {
            case 0:
                hia hiaVar = qiaVar.h;
                hiaVar.i = f;
                hiaVar.j = f2;
                this.d = f;
                this.e = f2;
                miaVar.a();
                return;
            default:
                hia hiaVar2 = qiaVar.h;
                hiaVar2.d = f;
                hiaVar2.e = f2;
                this.d = f;
                this.e = f2;
                miaVar.a();
                return;
        }
    }
}
