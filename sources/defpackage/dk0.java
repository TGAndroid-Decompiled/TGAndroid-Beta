package defpackage;
public final class dk0 implements jz7 {
    public final byte a;
    public final lk0 b;

    public dk0(lk0 lk0Var, byte b) {
        this.a = b;
        this.b = lk0Var;
    }

    @Override
    public final void A2(Object obj) {
        byte b = this.a;
        String str = null;
        lk0 lk0Var = this.b;
        switch (b) {
            case 0:
                qk0 qk0Var = (qk0) obj;
                if (qk0Var != null) {
                    lk0Var.W(qk0Var);
                    wk0 wk0Var = lk0Var.m0;
                    dq7 dq7Var = wk0Var.p;
                    if (dq7Var == null) {
                        dq7Var = new dq7();
                        wk0Var.p = dq7Var;
                    }
                    wk0.f(dq7Var, null);
                    return;
                }
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (lk0Var.R()) {
                        lk0Var.T();
                    } else {
                        wk0 wk0Var2 = lk0Var.m0;
                        String str2 = wk0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            sk0 sk0Var = wk0Var2.d;
                            if (sk0Var != null && (str = sk0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = lk0Var.q(2131689578);
                        }
                        lk0Var.U(13, str);
                        lk0Var.O(2);
                    }
                    lk0Var.m0.e(false);
                    return;
                }
                return;
        }
    }
}
