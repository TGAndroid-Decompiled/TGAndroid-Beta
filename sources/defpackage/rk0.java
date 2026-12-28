package defpackage;
public final class rk0 implements pz7 {
    public final byte a;
    public final zk0 b;

    public rk0(zk0 zk0Var, byte b) {
        this.a = b;
        this.b = zk0Var;
    }

    @Override
    public final void G0(Object obj) {
        byte b = this.a;
        String str = null;
        zk0 zk0Var = this.b;
        switch (b) {
            case 0:
                el0 el0Var = (el0) obj;
                if (el0Var != null) {
                    zk0Var.W(el0Var);
                    kl0 kl0Var = zk0Var.p0;
                    hq7 hq7Var = kl0Var.p;
                    if (hq7Var == null) {
                        hq7Var = new hq7();
                        kl0Var.p = hq7Var;
                    }
                    kl0.f(hq7Var, null);
                    return;
                }
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (zk0Var.R()) {
                        zk0Var.T();
                    } else {
                        kl0 kl0Var2 = zk0Var.p0;
                        String str2 = kl0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            gl0 gl0Var = kl0Var2.d;
                            if (gl0Var != null && (str = gl0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = zk0Var.q(2131689578);
                        }
                        zk0Var.U(13, str);
                        zk0Var.O(2);
                    }
                    zk0Var.p0.e(false);
                    return;
                }
                return;
        }
    }
}
