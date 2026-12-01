package defpackage;
public final class isb implements Runnable {
    public final byte a;
    public final ksb b;
    public final jsb c;

    public isb(ksb ksbVar, jsb jsbVar, byte b) {
        this.a = b;
        this.b = ksbVar;
        this.c = jsbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jsb jsbVar = this.c;
        ksb ksbVar = this.b;
        switch (b) {
            case 0:
                ksbVar.a(jsbVar);
                return;
            case 1:
                ksbVar.a(jsbVar);
                return;
            default:
                ksbVar.a(jsbVar);
                return;
        }
    }
}
