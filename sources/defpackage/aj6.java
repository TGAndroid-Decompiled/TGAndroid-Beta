package defpackage;

import org.telegram.messenger.a;
public final class aj6 implements Runnable {
    public final byte a;
    public final qj6 b;
    public final jq5 c;

    public aj6(qj6 qj6Var, jq5 jq5Var, byte b) {
        this.a = b;
        this.b = qj6Var;
        this.c = jq5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qj6 qj6Var = this.b;
                jq5 jq5Var = this.c;
                if (qj6Var.H != null && qj6Var.getParentActivity() != null) {
                    try {
                        ((mo2) jq5Var).x();
                        ((cff) a.j()).initializeMaps(a.b);
                        ((mo2) qj6Var.H).p(new dx(qj6Var, (byte) 9));
                        qj6Var.x0 = true;
                        if (qj6Var.y0) {
                            ((mo2) qj6Var.H).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                qj6 qj6Var2 = this.b;
                jq5 jq5Var2 = this.c;
                try {
                    ((mo2) jq5Var2).x();
                } catch (Exception unused) {
                }
                bm.f3(new aj6(qj6Var2, jq5Var2, (byte) 0));
                return;
        }
    }
}
