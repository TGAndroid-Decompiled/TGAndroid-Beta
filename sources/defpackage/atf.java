package defpackage;
public final class atf implements Runnable {
    public final byte a = 1;
    public final ctf b;
    public final btf c;
    public final qsf d;

    public atf(ctf ctfVar, qsf qsfVar, btf btfVar) {
        this.b = ctfVar;
        this.d = qsfVar;
        this.c = btfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qsf qsfVar = this.d;
        btf btfVar = this.c;
        ctf ctfVar = this.b;
        switch (b) {
            case 0:
                if (qsfVar != null) {
                    ctfVar.a(btfVar, qsfVar);
                    return;
                } else if (btfVar.e != null) {
                    ctfVar.c(btfVar);
                    return;
                } else {
                    ctfVar.e(btfVar);
                    return;
                }
            default:
                ctfVar.a(btfVar, qsfVar);
                return;
        }
    }

    public atf(ctf ctfVar, btf btfVar, qsf qsfVar) {
        this.b = ctfVar;
        this.c = btfVar;
        this.d = qsfVar;
    }
}
