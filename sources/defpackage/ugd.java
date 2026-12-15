package defpackage;
public final class ugd extends ihd {
    public final byte b = 0;
    public final Object c;

    public ugd(vgd vgdVar, vgd vgdVar2) {
        super(vgdVar2);
        this.c = vgdVar;
    }

    @Override
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((vgd) obj).J0(1);
                return;
            default:
                ((ph0) obj).a(new mv2(16, null, null));
                return;
        }
    }

    public ugd(ygd ygdVar, hhd hhdVar, ph0 ph0Var) {
        super(hhdVar);
        this.c = ph0Var;
    }
}
