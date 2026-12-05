package defpackage;
public final class en1 implements Runnable {
    public final byte a;
    public final d1a b;

    public en1(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                if (!d1aVar.N) {
                    d1aVar.N = true;
                    d1aVar.a(new en1(d1aVar, (byte) 2), false);
                    d1aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                d1aVar.dismiss();
                return;
            case 2:
                d1aVar.getClass();
                pl.e3(new en1(d1aVar, (byte) 4));
                return;
            case 3:
                pl.e3(new en1(d1aVar, (byte) 5));
                return;
            case 4:
                d1aVar.c();
                return;
            default:
                d1aVar.b();
                return;
        }
    }
}
