package defpackage;
public final class geb implements Runnable {
    public final byte a;
    public final qeb b;

    public geb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                qebVar.V = false;
                return;
            case 1:
                veb vebVar = qebVar.a0;
                h31.h(vebVar.c);
                super/*yx0*/.dismiss();
                return;
            case 2:
                qebVar.w.setLoading(false);
                veb vebVar2 = qebVar.a0;
                vebVar2.A0();
                vebVar2.h1.E(0);
                return;
            case 3:
                veb vebVar3 = qebVar.a0;
                vebVar3.C1 = 6;
                vebVar3.h1.E(1);
                return;
            case 4:
                qebVar.n.g(2);
                qebVar.f.forceLayout();
                qebVar.k();
                return;
            default:
                int i = qebVar.a;
                veb vebVar4 = qebVar.a0;
                if (i == 0) {
                    vebVar4.dismiss();
                    return;
                } else {
                    vebVar4.onBackPressed();
                    return;
                }
        }
    }
}
