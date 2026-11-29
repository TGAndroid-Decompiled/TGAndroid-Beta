package defpackage;
public final class oyc implements Runnable {
    public final byte a = 0;
    public final qyc b;
    public final pyc c;
    public final fyc d;

    public oyc(qyc qycVar, fyc fycVar, pyc pycVar) {
        this.b = qycVar;
        this.d = fycVar;
        this.c = pycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fyc fycVar = this.d;
        pyc pycVar = this.c;
        qyc qycVar = this.b;
        switch (b) {
            case 0:
                if (fycVar != null) {
                    qycVar.a(pycVar, fycVar);
                    return;
                } else if (pycVar.e != null) {
                    qycVar.c(pycVar);
                    return;
                } else {
                    qycVar.e(pycVar);
                    return;
                }
            default:
                qycVar.a(pycVar, fycVar);
                return;
        }
    }

    public oyc(qyc qycVar, pyc pycVar, fyc fycVar) {
        this.b = qycVar;
        this.c = pycVar;
        this.d = fycVar;
    }
}
