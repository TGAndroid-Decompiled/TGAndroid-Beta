package defpackage;
public final class kn1 implements Runnable {
    public final byte a;
    public final o1a b;

    public kn1(o1a o1aVar, byte b) {
        this.a = b;
        this.b = o1aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                if (!o1aVar.N) {
                    o1aVar.N = true;
                    o1aVar.a(new kn1(o1aVar, (byte) 2), false);
                    o1aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                o1aVar.dismiss();
                return;
            case 2:
                o1aVar.getClass();
                ul.e3(new kn1(o1aVar, (byte) 4));
                return;
            case 3:
                ul.e3(new kn1(o1aVar, (byte) 5));
                return;
            case 4:
                o1aVar.c();
                return;
            default:
                o1aVar.b();
                return;
        }
    }
}
