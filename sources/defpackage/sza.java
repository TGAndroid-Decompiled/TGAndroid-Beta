package defpackage;
public final class sza implements Runnable {
    public final byte a;
    public final uza b;

    public sza(uza uzaVar, byte b) {
        this.a = b;
        this.b = uzaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uza uzaVar = this.b;
        switch (b) {
            case 0:
                uzaVar.b();
                return;
            case 1:
                uzaVar.a();
                return;
            default:
                w21 w21Var = uzaVar.d;
                wza wzaVar = uzaVar.q;
                sza szaVar = uzaVar.p;
                y57 y57Var = uzaVar.b;
                if (!uzaVar.l) {
                    uzaVar.l = true;
                    y57Var.f((int) uzaVar.k, uzaVar.c(), true);
                    long j = wzaVar.g;
                    int i = wzaVar.a;
                    wzaVar.g = j + uzaVar.k;
                    ep7.f(i).k(224, new Object[0]);
                    uzaVar.k = 0L;
                    ep7.f(i).k(104, Long.valueOf(y57.B0(y57Var.k)), Integer.valueOf(y57Var.e1()), y57Var.k.reactions);
                }
                if (!uzaVar.m) {
                    uzaVar.m = true;
                    uzaVar.f.b = 5000L;
                    gl.r(szaVar);
                    gl.e3(szaVar, 5000L);
                    w21Var.k(true);
                    w21Var.w = szaVar;
                }
                uzaVar.e.b.setText(uzaVar.d());
                return;
        }
    }
}
