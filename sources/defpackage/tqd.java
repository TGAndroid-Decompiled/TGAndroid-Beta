package defpackage;
public final class tqd implements Runnable {
    public final byte a;
    public final vqd b;
    public final uqd c;

    public tqd(vqd vqdVar, uqd uqdVar, byte b) {
        this.a = b;
        this.b = vqdVar;
        this.c = uqdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uqd uqdVar = this.c;
        vqd vqdVar = this.b;
        switch (b) {
            case 0:
                vqdVar.a(uqdVar);
                return;
            case 1:
                vqdVar.a(uqdVar);
                return;
            default:
                vqdVar.a(uqdVar);
                return;
        }
    }
}
