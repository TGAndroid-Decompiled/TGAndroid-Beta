package defpackage;

import android.view.View;
public final class vm2 extends mrf {
    public final byte a;
    public final Object b;

    public vm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(View view, int i, int i2) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            case 1:
                ((dp2) view).getClass();
                return;
            case 2:
                k93 k93Var = (k93) view;
                k93Var.j3 = i;
                k93Var.q3.clear();
                if (k93Var.I1(6) + k93Var.K1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                k93Var.x3 = z;
                k93Var.L1();
                k93Var.M1(false);
                k93Var.B0(0);
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ah2 ah2Var = (ah2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (ym2) ah2Var.b;
                    }
                    return (bn2) ah2Var.d;
                }
                return (xm2) ah2Var.c;
            case 1:
                fp2 fp2Var = (fp2) obj;
                if (i == 2) {
                    return fp2Var.v1;
                }
                if (i == 0) {
                    return fp2Var.t1;
                }
                return fp2Var.u1;
            case 2:
                n93 n93Var = (n93) obj;
                k93 k93Var = new k93(n93Var, n93Var.getParentActivity());
                n93Var.e.add(k93Var);
                return k93Var;
            case 3:
                return (View) ((no7) obj).l1.get(i);
            default:
                w98 w98Var = (w98) obj;
                if (i == 1) {
                    return w98Var.h;
                }
                if (i == 0) {
                    return w98Var.n;
                }
                return null;
        }
    }

    @Override
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                if (!((fp2) obj).G1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((no7) obj).l1.size();
            default:
                return 2;
        }
    }

    @Override
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                if (i != 1) {
                    if (i != 2) {
                        return rf6.M0(2131747201, null).toUpperCase();
                    }
                    return rf6.M0(2131747200, null).toUpperCase();
                }
                return rf6.M0(2131747195, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                return "";
                            }
                            return rf6.M0(2131747896, null);
                        }
                        return rf6.M0(2131747894, null);
                    }
                    return rf6.M0(2131747897, null);
                }
                return rf6.M0(2131747898, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((fp2) this.b).G1 || i == 2) {
                    return 2;
                }
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 2:
            default:
                return super.h(i);
            case 3:
            case 4:
                return i;
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }
}
