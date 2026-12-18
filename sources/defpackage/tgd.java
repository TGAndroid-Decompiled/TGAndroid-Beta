package defpackage;
public final class tgd implements Runnable {
    public final byte a = 0;
    public final vgd b;
    public final ugd c;
    public final jgd d;

    public tgd(vgd vgdVar, jgd jgdVar, ugd ugdVar) {
        this.b = vgdVar;
        this.d = jgdVar;
        this.c = ugdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jgd jgdVar = this.d;
        ugd ugdVar = this.c;
        vgd vgdVar = this.b;
        switch (b) {
            case 0:
                if (jgdVar != null) {
                    vgdVar.a(ugdVar, jgdVar);
                    return;
                } else if (ugdVar.e != null) {
                    vgdVar.c(ugdVar);
                    return;
                } else {
                    vgdVar.e(ugdVar);
                    return;
                }
            default:
                vgdVar.a(ugdVar, jgdVar);
                return;
        }
    }

    public tgd(vgd vgdVar, ugd ugdVar, jgd jgdVar) {
        this.b = vgdVar;
        this.c = ugdVar;
        this.d = jgdVar;
    }
}
