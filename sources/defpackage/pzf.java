package defpackage;
public final class pzf implements Runnable {
    public final byte a;
    public final qzf b;

    public pzf(qzf qzfVar, byte b) {
        this.a = b;
        this.b = qzfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qzf qzfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new pzf(qzfVar, (byte) 1));
                return;
            default:
                qzfVar.a();
                return;
        }
    }
}
