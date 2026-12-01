package defpackage;
public final class g9b implements Runnable {
    public final byte a;
    public final u9b b;

    public g9b(u9b u9bVar, byte b) {
        this.a = b;
        this.b = u9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u9b u9bVar = this.b;
        switch (b) {
            case 0:
                u9bVar.j1.f();
                return;
            case 1:
                u9bVar.j1.f();
                return;
            case 2:
                u9bVar.dismiss();
                nv6.d0(u9bVar.a).i2(u9bVar.getContext(), u9bVar.I1, 1, u9bVar.B1, false, false);
                return;
            case 3:
                fg7.s1(u9bVar.a).H3("stickers", u9bVar.B1, 1, null);
                return;
            default:
                u9bVar.dismiss();
                nv6.d0(u9bVar.a).i2(u9bVar.getContext(), u9bVar.I1, 1, u9bVar.B1, false, false);
                return;
        }
    }
}
