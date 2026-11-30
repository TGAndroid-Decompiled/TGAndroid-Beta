package defpackage;
public final class a8b implements Runnable {
    public final byte a;
    public final p8b b;

    public a8b(p8b p8bVar, byte b) {
        this.a = b;
        this.b = p8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p8b p8bVar = this.b;
        switch (b) {
            case 0:
                p8bVar.n1.f();
                return;
            case 1:
                p8bVar.n1.f();
                return;
            case 2:
                p8bVar.dismiss();
                qu6.d0(p8bVar.a).i2(p8bVar.getContext(), p8bVar.M1, 1, p8bVar.F1, false, false);
                return;
            case 3:
                ef7.s1(p8bVar.a).H3("stickers", p8bVar.F1, 1, null);
                return;
            default:
                p8bVar.dismiss();
                qu6.d0(p8bVar.a).i2(p8bVar.getContext(), p8bVar.M1, 1, p8bVar.F1, false, false);
                return;
        }
    }
}
