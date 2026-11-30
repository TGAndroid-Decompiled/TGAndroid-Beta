package defpackage;
public final class bpa implements Runnable {
    public final byte a;
    public final xpa b;

    public bpa(xpa xpaVar, byte b) {
        this.a = b;
        this.b = xpaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xpa xpaVar = this.b;
        switch (b) {
            case 0:
                xpaVar.setVisibility(8);
                return;
            default:
                xpaVar.setVisibility(8);
                return;
        }
    }
}
