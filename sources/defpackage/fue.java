package defpackage;
public final class fue implements Runnable {
    public final byte a;
    public final hue b;
    public final gue c;

    public fue(hue hueVar, gue gueVar, byte b) {
        this.a = b;
        this.b = hueVar;
        this.c = gueVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gue gueVar = this.c;
        hue hueVar = this.b;
        switch (b) {
            case 0:
                hueVar.a(gueVar);
                return;
            case 1:
                hueVar.a(gueVar);
                return;
            default:
                hueVar.a(gueVar);
                return;
        }
    }
}
