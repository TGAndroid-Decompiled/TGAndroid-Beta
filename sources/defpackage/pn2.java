package defpackage;

import android.view.View;
public final class pn2 extends mnc {
    public final byte a;
    public final Object b;

    public pn2(Object obj, byte b) {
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
                ((yp2) view).getClass();
                return;
            case 2:
                da3 da3Var = (da3) view;
                da3Var.g3 = i;
                da3Var.n3.clear();
                if (da3Var.F1(6) + da3Var.H1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                da3Var.u3 = z;
                da3Var.I1();
                da3Var.J1(false);
                da3Var.z0(0);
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
                uh2 uh2Var = (uh2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (sn2) uh2Var.b;
                    }
                    return (un2) uh2Var.d;
                }
                return (rn2) uh2Var.c;
            case 1:
                aq2 aq2Var = (aq2) obj;
                if (i == 2) {
                    return aq2Var.s1;
                }
                if (i == 0) {
                    return aq2Var.q1;
                }
                return aq2Var.r1;
            case 2:
                ga3 ga3Var = (ga3) obj;
                da3 da3Var = new da3(ga3Var, ga3Var.getParentActivity());
                ga3Var.e.add(da3Var);
                return da3Var;
            case 3:
                return (View) ((eo7) obj).i1.get(i);
            default:
                n88 n88Var = (n88) obj;
                if (i == 1) {
                    return n88Var.h;
                }
                if (i == 0) {
                    return n88Var.n;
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
                if (!((aq2) obj).D1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((eo7) obj).i1.size();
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
                        return ue6.M0(2131747388, null).toUpperCase();
                    }
                    return ue6.M0(2131747387, null).toUpperCase();
                }
                return ue6.M0(2131747382, null).toUpperCase();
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
                            return ue6.M0(2131748041, null);
                        }
                        return ue6.M0(2131748039, null);
                    }
                    return ue6.M0(2131748042, null);
                }
                return ue6.M0(2131748043, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((aq2) this.b).D1 || i == 2) {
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
