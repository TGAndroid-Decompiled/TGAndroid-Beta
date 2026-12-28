package defpackage;
public final class cpf implements fw3 {
    public final byte a;
    public final hpf b;

    public cpf(hpf hpfVar, byte b) {
        this.a = b;
        this.b = hpfVar;
    }

    @Override
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        hpf hpfVar = this.b;
        switch (b) {
            case 0:
                hpfVar.c.setScaleX(f);
                hpfVar.c.setScaleY(f);
                return;
            default:
                hpfVar.T = f2;
                return;
        }
    }
}
