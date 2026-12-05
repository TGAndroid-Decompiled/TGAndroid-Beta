package defpackage;

import org.telegram.messenger.a;
public final class qg6 implements Runnable {
    public final byte a;
    public final gh6 b;
    public final ao5 c;

    public qg6(gh6 gh6Var, ao5 ao5Var, byte b) {
        this.a = b;
        this.b = gh6Var;
        this.c = ao5Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gh6 gh6Var = this.b;
                ao5 ao5Var = this.c;
                if (gh6Var.H != null && gh6Var.getParentActivity() != null) {
                    try {
                        ((rn2) ao5Var).v();
                        ((fcf) a.j()).initializeMaps(a.b);
                        ((rn2) gh6Var.H).m(new tw(gh6Var, (byte) 9));
                        gh6Var.x0 = true;
                        if (gh6Var.y0) {
                            ((rn2) gh6Var.H).B();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                gh6 gh6Var2 = this.b;
                ao5 ao5Var2 = this.c;
                try {
                    ((rn2) ao5Var2).v();
                } catch (Exception unused) {
                }
                pl.e3(new qg6(gh6Var2, ao5Var2, (byte) 0));
                return;
        }
    }
}
