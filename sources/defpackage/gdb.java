package defpackage;
public final class gdb implements Runnable {
    public final byte a;
    public final pdb b;

    public gdb(pdb pdbVar, byte b) {
        this.a = b;
        this.b = pdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pdb pdbVar = this.b;
        switch (b) {
            case 0:
                pdbVar.V = false;
                return;
            case 1:
                udb udbVar = pdbVar.a0;
                w21.h(udbVar.c);
                super/*nx0*/.dismiss();
                return;
            case 2:
                pdbVar.w.setLoading(false);
                udb udbVar2 = pdbVar.a0;
                udbVar2.G0();
                udbVar2.l1.F(0);
                return;
            case 3:
                udb udbVar3 = pdbVar.a0;
                udbVar3.G1 = 6;
                udbVar3.l1.F(1);
                return;
            case 4:
                pdbVar.n.g(2);
                pdbVar.f.forceLayout();
                pdbVar.k();
                return;
            default:
                int i = pdbVar.a;
                udb udbVar4 = pdbVar.a0;
                if (i == 0) {
                    udbVar4.dismiss();
                    return;
                } else {
                    udbVar4.onBackPressed();
                    return;
                }
        }
    }
}
