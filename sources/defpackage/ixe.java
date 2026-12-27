package defpackage;
public final class ixe implements Runnable {
    public final byte a;
    public final jxe b;

    public ixe(jxe jxeVar, byte b) {
        this.a = b;
        this.b = jxeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jxe jxeVar = this.b;
        switch (b) {
            case 0:
                an.h3(new ixe(jxeVar, (byte) 1));
                return;
            default:
                jxeVar.a();
                return;
        }
    }
}
