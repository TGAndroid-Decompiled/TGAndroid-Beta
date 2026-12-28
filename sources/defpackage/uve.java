package defpackage;
public final class uve implements Runnable {
    public final byte a;
    public final nwe b;

    public uve(nwe nweVar, byte b) {
        this.a = b;
        this.b = nweVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nwe nweVar = this.b;
        switch (b) {
            case 0:
                if (nweVar.i()) {
                    nweVar.j();
                    return;
                }
                return;
            default:
                cwe cweVar = nweVar.N;
                cweVar.I1(true);
                awe aweVar = nweVar.y;
                aweVar.I1(true);
                nweVar.Q.a(true, true);
                nm.a4(aweVar);
                nm.a4(cweVar);
                return;
        }
    }
}
