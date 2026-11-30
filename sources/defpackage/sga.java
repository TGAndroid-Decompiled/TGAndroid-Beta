package defpackage;
public final class sga extends uga {
    public final byte f;
    public final rga g;
    public final vga h;

    public sga(vga vgaVar, rga rgaVar, byte b) {
        this.f = b;
        this.h = vgaVar;
        this.g = rgaVar;
    }

    @Override
    public final void a() {
        byte b = this.f;
        vga vgaVar = this.h;
        switch (b) {
            case 0:
                mga mgaVar = vgaVar.h;
                float f = mgaVar.i;
                float f2 = mgaVar.j;
                this.d = f;
                this.e = f2;
                return;
            default:
                mga mgaVar2 = vgaVar.h;
                float f3 = mgaVar2.d;
                float f4 = mgaVar2.e;
                this.d = f3;
                this.e = f4;
                return;
        }
    }

    @Override
    public final void b(float f, float f2) {
        byte b = this.f;
        rga rgaVar = this.g;
        vga vgaVar = this.h;
        switch (b) {
            case 0:
                mga mgaVar = vgaVar.h;
                mgaVar.i = f;
                mgaVar.j = f2;
                this.d = f;
                this.e = f2;
                rgaVar.a();
                return;
            default:
                mga mgaVar2 = vgaVar.h;
                mgaVar2.d = f;
                mgaVar2.e = f2;
                this.d = f;
                this.e = f2;
                rgaVar.a();
                return;
        }
    }
}
