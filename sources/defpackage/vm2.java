package defpackage;

import android.view.View;
public final class vm2 extends elc {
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
                ((ep2) view).getClass();
                return;
            case 2:
                g93 g93Var = (g93) view;
                g93Var.g3 = i;
                g93Var.n3.clear();
                if (g93Var.C1(6) + g93Var.E1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                g93Var.u3 = z;
                g93Var.F1();
                g93Var.G1(false);
                g93Var.y0(0);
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
                    return (an2) ah2Var.d;
                }
                return (xm2) ah2Var.c;
            case 1:
                gp2 gp2Var = (gp2) obj;
                if (i == 2) {
                    return gp2Var.w1;
                }
                if (i == 0) {
                    return gp2Var.u1;
                }
                return gp2Var.v1;
            case 2:
                j93 j93Var = (j93) obj;
                g93 g93Var = new g93(j93Var, j93Var.getParentActivity());
                j93Var.e.add(g93Var);
                return g93Var;
            case 3:
                return (View) ((dm7) obj).m1.get(i);
            default:
                g68 g68Var = (g68) obj;
                if (i == 1) {
                    return g68Var.h;
                }
                if (i == 0) {
                    return g68Var.n;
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
                if (!((gp2) obj).H1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((dm7) obj).m1.size();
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
                        return sc6.M0(2131747388, null).toUpperCase();
                    }
                    return sc6.M0(2131747387, null).toUpperCase();
                }
                return sc6.M0(2131747382, null).toUpperCase();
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
                            return sc6.M0(2131748041, null);
                        }
                        return sc6.M0(2131748039, null);
                    }
                    return sc6.M0(2131748042, null);
                }
                return sc6.M0(2131748043, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((gp2) this.b).H1 || i == 2) {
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
