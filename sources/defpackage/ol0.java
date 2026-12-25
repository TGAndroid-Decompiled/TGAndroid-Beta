package defpackage;
public final class ol0 implements n68 {
    public final byte a;
    public final wl0 b;

    public ol0(wl0 wl0Var, byte b) {
        this.a = b;
        this.b = wl0Var;
    }

    @Override
    public final void j1(Object obj) {
        byte b = this.a;
        String str = null;
        wl0 wl0Var = this.b;
        switch (b) {
            case 0:
                bm0 bm0Var = (bm0) obj;
                if (bm0Var != null) {
                    wl0Var.W(bm0Var);
                    hm0 hm0Var = wl0Var.p0;
                    bx7 bx7Var = hm0Var.p;
                    if (bx7Var == null) {
                        bx7Var = new bx7();
                        hm0Var.p = bx7Var;
                    }
                    hm0.f(bx7Var, null);
                    return;
                }
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (wl0Var.R()) {
                        wl0Var.T();
                    } else {
                        hm0 hm0Var2 = wl0Var.p0;
                        String str2 = hm0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            dm0 dm0Var = hm0Var2.d;
                            if (dm0Var != null && (str = dm0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = wl0Var.q(2131689578);
                        }
                        wl0Var.U(13, str);
                        wl0Var.O(2);
                    }
                    wl0Var.p0.e(false);
                    return;
                }
                return;
        }
    }
}
