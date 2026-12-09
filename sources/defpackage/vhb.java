package defpackage;
public final class vhb implements Runnable {
    public final byte a;
    public final fib b;

    public vhb(fib fibVar, byte b) {
        this.a = b;
        this.b = fibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                fibVar.V = false;
                return;
            case 1:
                kib kibVar = fibVar.a0;
                e41.h(kibVar.c);
                super/*vy0*/.dismiss();
                return;
            case 2:
                fibVar.w.setLoading(false);
                kib kibVar2 = fibVar.a0;
                kibVar2.A0();
                kibVar2.h1.E(0);
                return;
            case 3:
                kib kibVar3 = fibVar.a0;
                kibVar3.C1 = 6;
                kibVar3.h1.E(1);
                return;
            case 4:
                fibVar.n.g(2);
                fibVar.f.forceLayout();
                fibVar.k();
                return;
            default:
                int i = fibVar.a;
                kib kibVar4 = fibVar.a0;
                if (i == 0) {
                    kibVar4.dismiss();
                    return;
                } else {
                    kibVar4.onBackPressed();
                    return;
                }
        }
    }
}
