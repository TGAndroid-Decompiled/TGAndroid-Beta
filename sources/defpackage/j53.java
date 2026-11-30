package defpackage;
public final class j53 implements Runnable {
    public final byte a;
    public final p53 b;

    public j53(p53 p53Var, byte b) {
        this.a = b;
        this.b = p53Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                p53Var.a.invalidate();
                return;
            default:
                st stVar = p53Var.c;
                if (stVar.getParent() != null) {
                    if (p53Var.d) {
                        hl.C2(stVar);
                    } else {
                        try {
                            p53Var.b.removeView(stVar);
                        } catch (Exception unused) {
                        }
                    }
                    hk8 hk8Var = p53Var.q;
                    if (hk8Var != null) {
                        hk8Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
