package defpackage;
public final class pn1 implements Runnable {
    public final byte a;
    public final l4a b;

    public pn1(l4a l4aVar, byte b) {
        this.a = b;
        this.b = l4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l4a l4aVar = this.b;
        switch (b) {
            case 0:
                if (!l4aVar.Q) {
                    l4aVar.Q = true;
                    l4aVar.a(new pn1(l4aVar, (byte) 2), false);
                    l4aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                l4aVar.dismiss();
                return;
            case 2:
                l4aVar.getClass();
                nm.h3(new pn1(l4aVar, (byte) 4));
                return;
            case 3:
                nm.h3(new pn1(l4aVar, (byte) 5));
                return;
            case 4:
                l4aVar.c();
                return;
            default:
                l4aVar.b();
                return;
        }
    }
}
