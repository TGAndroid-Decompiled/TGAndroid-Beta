package defpackage;

import android.view.View;
public final class tn2 extends plc {
    public final byte a;
    public final Object b;

    public tn2(Object obj, byte b) {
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
                ((bq2) view).getClass();
                return;
            case 2:
                fa3 fa3Var = (fa3) view;
                fa3Var.g3 = i;
                fa3Var.n3.clear();
                if (fa3Var.B1(6) + fa3Var.D1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                fa3Var.u3 = z;
                fa3Var.E1();
                fa3Var.F1(false);
                fa3Var.x0(0);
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
                zh2 zh2Var = (zh2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (wn2) zh2Var.b;
                    }
                    return (yn2) zh2Var.d;
                }
                return (vn2) zh2Var.c;
            case 1:
                dq2 dq2Var = (dq2) obj;
                if (i == 2) {
                    return dq2Var.w1;
                }
                if (i == 0) {
                    return dq2Var.u1;
                }
                return dq2Var.v1;
            case 2:
                ia3 ia3Var = (ia3) obj;
                fa3 fa3Var = new fa3(ia3Var, ia3Var.getParentActivity());
                ia3Var.e.add(fa3Var);
                return fa3Var;
            case 3:
                return (View) ((ym7) obj).m1.get(i);
            default:
                p68 p68Var = (p68) obj;
                if (i == 1) {
                    return p68Var.h;
                }
                if (i == 0) {
                    return p68Var.n;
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
                if (!((dq2) obj).H1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((ym7) obj).m1.size();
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
                        return nd6.M0(2131747364, null).toUpperCase();
                    }
                    return nd6.M0(2131747363, null).toUpperCase();
                }
                return nd6.M0(2131747358, null).toUpperCase();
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
                            return nd6.M0(2131748017, null);
                        }
                        return nd6.M0(2131748015, null);
                    }
                    return nd6.M0(2131748018, null);
                }
                return nd6.M0(2131748019, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((dq2) this.b).H1 || i == 2) {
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
