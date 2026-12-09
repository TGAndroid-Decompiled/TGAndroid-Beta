package defpackage;
public final class pn1 implements Runnable {
    public final byte a;
    public final j2a b;

    public pn1(j2a j2aVar, byte b) {
        this.a = b;
        this.b = j2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j2a j2aVar = this.b;
        switch (b) {
            case 0:
                if (!j2aVar.N) {
                    j2aVar.N = true;
                    j2aVar.a(new pn1(j2aVar, (byte) 2), false);
                    j2aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                j2aVar.dismiss();
                return;
            case 2:
                j2aVar.getClass();
                bm.f3(new pn1(j2aVar, (byte) 4));
                return;
            case 3:
                bm.f3(new pn1(j2aVar, (byte) 5));
                return;
            case 4:
                j2aVar.c();
                return;
            default:
                j2aVar.b();
                return;
        }
    }
}
