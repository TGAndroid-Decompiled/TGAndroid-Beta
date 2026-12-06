package defpackage;

import android.view.View;
public final class ho2 extends kqc {
    public final byte a;
    public final Object b;

    public ho2(Object obj, byte b) {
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
                ((qq2) view).getClass();
                return;
            case 2:
                bb3 bb3Var = (bb3) view;
                bb3Var.h3 = i;
                bb3Var.o3.clear();
                if (bb3Var.G1(6) + bb3Var.I1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                bb3Var.v3 = z;
                bb3Var.J1();
                bb3Var.K1(false);
                bb3Var.z0(0);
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
                        return (ko2) mi2Var.b;
                    }
                    return (no2) mi2Var.d;
                }
                return (jo2) mi2Var.c;
            case 1:
                sq2 sq2Var = (sq2) obj;
                if (i == 2) {
                    return sq2Var.s1;
                }
                if (i == 0) {
                    return sq2Var.q1;
                }
                return sq2Var.r1;
            case 2:
                eb3 eb3Var = (eb3) obj;
                bb3 bb3Var = new bb3(eb3Var, eb3Var.getParentActivity());
                eb3Var.e.add(bb3Var);
                return bb3Var;
            case 3:
                return (View) ((mp7) obj).i1.get(i);
            default:
                wa8 wa8Var = (wa8) obj;
                if (i == 1) {
                    return wa8Var.h;
                }
                if (i == 0) {
                    return wa8Var.n;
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
                if (!((sq2) obj).D1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((mp7) obj).i1.size();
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
                        return fg6.M0(2131747344, null).toUpperCase();
                    }
                    return fg6.M0(2131747343, null).toUpperCase();
                }
                return fg6.M0(2131747338, null).toUpperCase();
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
                            return fg6.M0(2131748039, null);
                        }
                        return fg6.M0(2131748037, null);
                    }
                    return fg6.M0(2131748040, null);
                }
                return fg6.M0(2131748041, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((sq2) this.b).D1 || i == 2) {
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
