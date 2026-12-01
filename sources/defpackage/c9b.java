package defpackage;
public final class c9b implements Runnable {
    public final byte a;
    public final q9b b;

    public c9b(q9b q9bVar, byte b) {
        this.a = b;
        this.b = q9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q9b q9bVar = this.b;
        switch (b) {
            case 0:
                q9bVar.j1.f();
                return;
            case 1:
                q9bVar.j1.f();
                return;
            case 2:
                q9bVar.dismiss();
                nv6.d0(q9bVar.a).i2(q9bVar.getContext(), q9bVar.I1, 1, q9bVar.B1, false, false);
                return;
            case 3:
                fg7.s1(q9bVar.a).H3("stickers", q9bVar.B1, 1, null);
                return;
            default:
                q9bVar.dismiss();
                nv6.d0(q9bVar.a).i2(q9bVar.getContext(), q9bVar.I1, 1, q9bVar.B1, false, false);
                return;
        }
    }
}
