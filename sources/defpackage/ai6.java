package defpackage;

import org.telegram.messenger.a;
public final class ai6 implements Runnable {
    public final byte a;
    public final qi6 b;
    public final kp5 c;

    public ai6(qi6 qi6Var, kp5 kp5Var, byte b) {
        this.a = b;
        this.b = qi6Var;
        this.c = kp5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qi6 qi6Var = this.b;
                kp5 kp5Var = this.c;
                if (qi6Var.H != null && qi6Var.getParentActivity() != null) {
                    try {
                        ((ao2) kp5Var).y();
                        ((edf) a.j()).initializeMaps(a.b);
                        ((ao2) qi6Var.H).o(new dx(qi6Var, (byte) 9));
                        qi6Var.x0 = true;
                        if (qi6Var.y0) {
                            ((ao2) qi6Var.H).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                qi6 qi6Var2 = this.b;
                kp5 kp5Var2 = this.c;
                try {
                    ((ao2) kp5Var2).y();
                } catch (Exception unused) {
                }
                bm.f3(new ai6(qi6Var2, kp5Var2, (byte) 0));
                return;
        }
    }
}
