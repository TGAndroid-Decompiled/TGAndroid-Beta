package defpackage;
public final class gbb implements Runnable {
    public final byte a;
    public final wbb b;

    public gbb(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                wbbVar.J1 = true;
                wbbVar.A0(null);
                bm.h3(new gbb(wbbVar, (byte) 1), 240L);
                return;
            case 1:
                wbbVar.dismiss();
                return;
            default:
                lbb lbbVar = wbbVar.o1;
                lbbVar.G = false;
                lbbVar.invalidate();
                return;
        }
    }
}
