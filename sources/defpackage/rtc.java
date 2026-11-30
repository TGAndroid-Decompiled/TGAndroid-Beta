package defpackage;
public final class rtc implements Runnable {
    public final byte a;
    public final utc b;

    public rtc(utc utcVar, byte b) {
        this.a = b;
        this.b = utcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        utc utcVar = this.b;
        switch (b) {
            case 0:
                utcVar.performClick();
                return;
            default:
                utcVar.h.invalidate();
                utcVar.n.invalidate();
                utcVar.e.invalidate();
                return;
        }
    }
}
