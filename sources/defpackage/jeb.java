package defpackage;
public final class jeb implements Runnable {
    public final byte a;
    public final teb b;

    public jeb(teb tebVar, byte b) {
        this.a = b;
        this.b = tebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        teb tebVar = this.b;
        switch (b) {
            case 0:
                tebVar.V = false;
                return;
            case 1:
                yeb yebVar = tebVar.a0;
                h31.h(yebVar.c);
                super/*yx0*/.dismiss();
                return;
            case 2:
                tebVar.w.setLoading(false);
                yeb yebVar2 = tebVar.a0;
                yebVar2.A0();
                yebVar2.h1.E(0);
                return;
            case 3:
                yeb yebVar3 = tebVar.a0;
                yebVar3.C1 = 6;
                yebVar3.h1.E(1);
                return;
            case 4:
                tebVar.n.g(2);
                tebVar.f.forceLayout();
                tebVar.k();
                return;
            default:
                int i = tebVar.a;
                yeb yebVar4 = tebVar.a0;
                if (i == 0) {
                    yebVar4.dismiss();
                    return;
                } else {
                    yebVar4.onBackPressed();
                    return;
                }
        }
    }
}
