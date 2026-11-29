package defpackage;
public final class n6d implements Runnable {
    public final byte a;
    public final Object b;

    public n6d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nba nbaVar = (nba) obj;
                ((wu9) nbaVar.d).f(new o6d(nbaVar));
                return;
            default:
                tz tzVar = (tz) obj;
                tzVar.c2.setTranslationX(tzVar.b2.getAnimatedWidth() + hm.L(28.0f));
                return;
        }
    }
}
