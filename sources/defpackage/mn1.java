package defpackage;
public final class mn1 implements Runnable {
    public final byte a;
    public final a2a b;

    public mn1(a2a a2aVar, byte b) {
        this.a = b;
        this.b = a2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a2a a2aVar = this.b;
        switch (b) {
            case 0:
                if (!a2aVar.N) {
                    a2aVar.N = true;
                    a2aVar.a(new mn1(a2aVar, (byte) 2), false);
                    a2aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                a2aVar.dismiss();
                return;
            case 2:
                a2aVar.getClass();
                am.f3(new mn1(a2aVar, (byte) 4));
                return;
            case 3:
                am.f3(new mn1(a2aVar, (byte) 5));
                return;
            case 4:
                a2aVar.c();
                return;
            default:
                a2aVar.b();
                return;
        }
    }
}
