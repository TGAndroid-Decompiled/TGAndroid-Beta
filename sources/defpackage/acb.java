package defpackage;
public final class acb implements Runnable {
    public final byte a;
    public final jcb b;

    public acb(jcb jcbVar, byte b) {
        this.a = b;
        this.b = jcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jcb jcbVar = this.b;
        switch (b) {
            case 0:
                jcbVar.V = false;
                return;
            case 1:
                ocb ocbVar = jcbVar.a0;
                w21.h(ocbVar.c);
                super/*nx0*/.dismiss();
                return;
            case 2:
                jcbVar.w.setLoading(false);
                ocb ocbVar2 = jcbVar.a0;
                ocbVar2.G0();
                ocbVar2.l1.F(0);
                return;
            case 3:
                ocb ocbVar3 = jcbVar.a0;
                ocbVar3.G1 = 6;
                ocbVar3.l1.F(1);
                return;
            case 4:
                jcbVar.n.g(2);
                jcbVar.f.forceLayout();
                jcbVar.k();
                return;
            default:
                int i = jcbVar.a;
                ocb ocbVar4 = jcbVar.a0;
                if (i == 0) {
                    ocbVar4.dismiss();
                    return;
                } else {
                    ocbVar4.onBackPressed();
                    return;
                }
        }
    }
}
