package defpackage;
public final class f9b implements Runnable {
    public final byte a;
    public final t9b b;

    public f9b(t9b t9bVar, byte b) {
        this.a = b;
        this.b = t9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t9b t9bVar = this.b;
        switch (b) {
            case 0:
                t9bVar.j1.f();
                return;
            case 1:
                t9bVar.j1.f();
                return;
            case 2:
                t9bVar.dismiss();
                ov6.d0(t9bVar.a).i2(t9bVar.getContext(), t9bVar.I1, 1, t9bVar.B1, false, false);
                return;
            case 3:
                fg7.s1(t9bVar.a).H3("stickers", t9bVar.B1, 1, null);
                return;
            default:
                t9bVar.dismiss();
                ov6.d0(t9bVar.a).i2(t9bVar.getContext(), t9bVar.I1, 1, t9bVar.B1, false, false);
                return;
        }
    }
}
