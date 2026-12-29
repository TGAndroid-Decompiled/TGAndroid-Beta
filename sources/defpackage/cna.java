package defpackage;
public final class cna extends ena {
    public final byte f;
    public final bna g;
    public final fna h;

    public cna(fna fnaVar, bna bnaVar, byte b) {
        this.f = b;
        this.h = fnaVar;
        this.g = bnaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        fna fnaVar = this.h;
        switch (b) {
            case 0:
                vma vmaVar = fnaVar.h;
                float f = vmaVar.i;
                float f2 = vmaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                vma vmaVar2 = fnaVar.h;
                float f3 = vmaVar2.d;
                float f4 = vmaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        bna bnaVar = this.g;
        fna fnaVar = this.h;
        switch (b) {
            case 0:
                vma vmaVar = fnaVar.h;
                vmaVar.i = f;
                vmaVar.j = f2;
                this.d = f;
                this.e = f2;
                bnaVar.a();
                return;
            default:
                vma vmaVar2 = fnaVar.h;
                vmaVar2.d = f;
                vmaVar2.e = f2;
                this.d = f;
                this.e = f2;
                bnaVar.a();
                return;
        }
    }
}
