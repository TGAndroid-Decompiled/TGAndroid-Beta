package defpackage;
public final class on1 implements Runnable {
    public final byte a;
    public final q2a b;

    public on1(q2a q2aVar, byte b) {
        this.a = b;
        this.b = q2aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q2a q2aVar = this.b;
        switch (b) {
            case 0:
                if (!q2aVar.Q) {
                    q2aVar.Q = true;
                    q2aVar.a(new on1(q2aVar, (byte) 2), false);
                    q2aVar.s.invalidate();
                    return;
                }
                return;
            case 1:
                q2aVar.dismiss();
                return;
            case 2:
                q2aVar.getClass();
                nm.h3(new on1(q2aVar, (byte) 4));
                return;
            case 3:
                nm.h3(new on1(q2aVar, (byte) 5));
                return;
            case 4:
                q2aVar.c();
                return;
            default:
                q2aVar.b();
                return;
        }
    }
}
