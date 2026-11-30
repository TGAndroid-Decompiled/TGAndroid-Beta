package defpackage;
public final class h53 implements Runnable {
    public final byte a;
    public final n53 b;

    public h53(n53 n53Var, byte b) {
        this.a = b;
        this.b = n53Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n53 n53Var = this.b;
        switch (b) {
            case 0:
                n53Var.a.invalidate();
                return;
            default:
                st stVar = n53Var.c;
                if (stVar.getParent() != null) {
                    if (n53Var.d) {
                        gl.C2(stVar);
                    } else {
                        try {
                            n53Var.b.removeView(stVar);
                        } catch (Exception unused) {
                        }
                    }
                    om8 om8Var = n53Var.q;
                    if (om8Var != null) {
                        om8Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
