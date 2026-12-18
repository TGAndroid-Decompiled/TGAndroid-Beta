package defpackage;

import android.view.View;
public final class cq2 extends h3d {
    public final byte a;
    public final Object b;

    public cq2(Object obj, byte b) {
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
                ((ls2) view).getClass();
                return;
            case 2:
                yc3 yc3Var = (yc3) view;
                yc3Var.k3 = i;
                yc3Var.r3.clear();
                if (yc3Var.G1(6) + yc3Var.I1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                yc3Var.y3 = z;
                yc3Var.J1();
                yc3Var.K1(false);
                yc3Var.B0(0);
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
                fk2 fk2Var = (fk2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (fq2) fk2Var.b;
                    }
                    return (iq2) fk2Var.d;
                }
                return (eq2) fk2Var.c;
            case 1:
                ns2 ns2Var = (ns2) obj;
                if (i == 2) {
                    return ns2Var.v1;
                }
                if (i == 0) {
                    return ns2Var.t1;
                }
                return ns2Var.u1;
            case 2:
                bd3 bd3Var = (bd3) obj;
                yc3 yc3Var = new yc3(bd3Var, bd3Var.getParentActivity());
                bd3Var.e.add(yc3Var);
                return yc3Var;
            case 3:
                return (View) ((mx7) obj).l1.get(i);
            default:
                qj8 qj8Var = (qj8) obj;
                if (i == 1) {
                    return qj8Var.h;
                }
                if (i == 0) {
                    return qj8Var.n;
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
                if (!((ns2) obj).G1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((mx7) obj).l1.size();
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
                        return on6.M0(2131747275, null).toUpperCase();
                    }
                    return on6.M0(2131747274, null).toUpperCase();
                }
                return on6.M0(2131747269, null).toUpperCase();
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
                            return on6.M0(2131747970, null);
                        }
                        return on6.M0(2131747968, null);
                    }
                    return on6.M0(2131747971, null);
                }
                return on6.M0(2131747972, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((ns2) this.b).G1 || i == 2) {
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
