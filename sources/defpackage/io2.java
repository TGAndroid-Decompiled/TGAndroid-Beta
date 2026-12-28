package defpackage;

import android.view.View;
public final class io2 extends lff {
    public final byte a;
    public final Object b;

    public io2(Object obj, byte b) {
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
                ((rq2) view).getClass();
                return;
            case 2:
                xa3 xa3Var = (xa3) view;
                xa3Var.j3 = i;
                xa3Var.q3.clear();
                if (xa3Var.I1(6) + xa3Var.K1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                xa3Var.x3 = z;
                xa3Var.L1();
                xa3Var.M1(false);
                xa3Var.B0(0);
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
                mi2 mi2Var = (mi2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (lo2) mi2Var.b;
                    }
                    return (oo2) mi2Var.d;
                }
                return (ko2) mi2Var.c;
            case 1:
                tq2 tq2Var = (tq2) obj;
                if (i == 2) {
                    return tq2Var.v1;
                }
                if (i == 0) {
                    return tq2Var.t1;
                }
                return tq2Var.u1;
            case 2:
                ab3 ab3Var = (ab3) obj;
                xa3 xa3Var = new xa3(ab3Var, ab3Var.getParentActivity());
                ab3Var.e.add(xa3Var);
                return xa3Var;
            case 3:
                return (View) ((or7) obj).l1.get(i);
            default:
                uc8 uc8Var = (uc8) obj;
                if (i == 1) {
                    return uc8Var.h;
                }
                if (i == 0) {
                    return uc8Var.n;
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
                if (!((tq2) obj).G1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((or7) obj).l1.size();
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
                        return ki6.M0(2131747234, null).toUpperCase();
                    }
                    return ki6.M0(2131747233, null).toUpperCase();
                }
                return ki6.M0(2131747228, null).toUpperCase();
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
                            return ki6.M0(2131747929, null);
                        }
                        return ki6.M0(2131747927, null);
                    }
                    return ki6.M0(2131747930, null);
                }
                return ki6.M0(2131747931, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((tq2) this.b).G1 || i == 2) {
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
