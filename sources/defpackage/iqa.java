package defpackage;
public final class iqa implements Runnable {
    public final byte a;
    public final dra b;

    public iqa(dra draVar, byte b) {
        this.a = b;
        this.b = draVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dra draVar = this.b;
        switch (b) {
            case 0:
                draVar.setVisibility(8);
                return;
            default:
                draVar.setVisibility(8);
                return;
        }
    }
}
