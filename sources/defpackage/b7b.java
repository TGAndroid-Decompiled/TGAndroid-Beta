package defpackage;
public final class b7b implements Runnable {
    public final byte a;
    public final p7b b;

    public b7b(p7b p7bVar, byte b) {
        this.a = b;
        this.b = p7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p7b p7bVar = this.b;
        switch (b) {
            case 0:
                p7bVar.n1.f();
                return;
            case 1:
                p7bVar.n1.f();
                return;
            case 2:
                p7bVar.dismiss();
                iu6.d0(p7bVar.a).i2(p7bVar.getContext(), p7bVar.M1, 1, p7bVar.F1, false, false);
                return;
            case 3:
                ye7.t1(p7bVar.a).I3("stickers", p7bVar.F1, 1, null);
                return;
            default:
                p7bVar.dismiss();
                iu6.d0(p7bVar.a).i2(p7bVar.getContext(), p7bVar.M1, 1, p7bVar.F1, false, false);
                return;
        }
    }
}
