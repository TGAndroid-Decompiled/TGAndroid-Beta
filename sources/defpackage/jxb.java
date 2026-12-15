package defpackage;
public final class jxb implements Runnable {
    public final byte a;
    public final lxb b;
    public final kxb c;

    public jxb(lxb lxbVar, kxb kxbVar, byte b) {
        this.a = b;
        this.b = lxbVar;
        this.c = kxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kxb kxbVar = this.c;
        lxb lxbVar = this.b;
        switch (b) {
            case 0:
                lxbVar.a(kxbVar);
                return;
            case 1:
                lxbVar.a(kxbVar);
                return;
            default:
                lxbVar.a(kxbVar);
                return;
        }
    }
}
