package defpackage;
public final class gkc implements Runnable {
    public final byte a;
    public final ykc b;

    public gkc(ykc ykcVar, byte b) {
        this.a = b;
        this.b = ykcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ykc ykcVar = this.b;
        switch (b) {
            case 0:
                if (ykcVar.i()) {
                    ykcVar.j();
                    return;
                }
                return;
            default:
                okc okcVar = ykcVar.N;
                okcVar.I1(true);
                mkc mkcVar = ykcVar.y;
                mkcVar.I1(true);
                ykcVar.Q.a(true, true);
                cn.Z3(mkcVar);
                cn.Z3(okcVar);
                return;
        }
    }
}
