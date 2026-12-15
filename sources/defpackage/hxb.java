package defpackage;
public final class hxb implements Runnable {
    public final byte a;
    public final jxb b;
    public final ixb c;

    public hxb(jxb jxbVar, ixb ixbVar, byte b) {
        this.a = b;
        this.b = jxbVar;
        this.c = ixbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ixb ixbVar = this.c;
        jxb jxbVar = this.b;
        switch (b) {
            case 0:
                jxbVar.a(ixbVar);
                return;
            case 1:
                jxbVar.a(ixbVar);
                return;
            default:
                jxbVar.a(ixbVar);
                return;
        }
    }
}
