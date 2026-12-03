package defpackage;
public final class mia extends oia {
    public final byte f;
    public final lia g;
    public final pia h;

    public mia(pia piaVar, lia liaVar, byte b) {
        this.f = b;
        this.h = piaVar;
        this.g = liaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        pia piaVar = this.h;
        switch (b) {
            case 0:
                gia giaVar = piaVar.h;
                float f = giaVar.i;
                float f2 = giaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                gia giaVar2 = piaVar.h;
                float f3 = giaVar2.d;
                float f4 = giaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        lia liaVar = this.g;
        pia piaVar = this.h;
        switch (b) {
            case 0:
                gia giaVar = piaVar.h;
                giaVar.i = f;
                giaVar.j = f2;
                this.d = f;
                this.e = f2;
                liaVar.a();
                return;
            default:
                gia giaVar2 = piaVar.h;
                giaVar2.d = f;
                giaVar2.e = f2;
                this.d = f;
                this.e = f2;
                liaVar.a();
                return;
        }
    }
}
