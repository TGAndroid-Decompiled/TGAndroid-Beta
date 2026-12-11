package defpackage;

import android.view.View;
public final class mo2 extends uqc {
    public final byte a;
    public final Object b;

    public mo2(Object obj, byte b) {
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
                ((uq2) view).getClass();
                return;
            case 2:
                eb3 eb3Var = (eb3) view;
                eb3Var.h3 = i;
                eb3Var.o3.clear();
                if (eb3Var.G1(6) + eb3Var.I1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                eb3Var.v3 = z;
                eb3Var.J1();
                eb3Var.K1(false);
                eb3Var.z0(0);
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
                qi2 qi2Var = (qi2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (po2) qi2Var.b;
                    }
                    return (so2) qi2Var.d;
                }
                return (oo2) qi2Var.c;
            case 1:
                wq2 wq2Var = (wq2) obj;
                if (i == 2) {
                    return wq2Var.s1;
                }
                if (i == 0) {
                    return wq2Var.q1;
                }
                return wq2Var.r1;
            case 2:
                hb3 hb3Var = (hb3) obj;
                eb3 eb3Var = new eb3(hb3Var, hb3Var.getParentActivity());
                hb3Var.e.add(eb3Var);
                return eb3Var;
            case 3:
                return (View) ((hq7) obj).i1.get(i);
            default:
                sb8 sb8Var = (sb8) obj;
                if (i == 1) {
                    return sb8Var.h;
                }
                if (i == 0) {
                    return sb8Var.n;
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
                if (!((wq2) obj).D1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((hq7) obj).i1.size();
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
                        return jh6.M0(2131747327, null).toUpperCase();
                    }
                    return jh6.M0(2131747326, null).toUpperCase();
                }
                return jh6.M0(2131747321, null).toUpperCase();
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
                            return jh6.M0(2131748022, null);
                        }
                        return jh6.M0(2131748020, null);
                    }
                    return jh6.M0(2131748023, null);
                }
                return jh6.M0(2131748024, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((wq2) this.b).D1 || i == 2) {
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
