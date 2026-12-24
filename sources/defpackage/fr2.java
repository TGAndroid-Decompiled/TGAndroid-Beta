package defpackage;

import android.view.View;
public final class fr2 extends r5d {
    public final byte a;
    public final Object b;

    public fr2(Object obj, byte b) {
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
                ((ot2) view).getClass();
                return;
            case 2:
                ce3 ce3Var = (ce3) view;
                ce3Var.j3 = i;
                ce3Var.q3.clear();
                if (ce3Var.H1(6) + ce3Var.J1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                ce3Var.x3 = z;
                ce3Var.K1();
                ce3Var.L1(false);
                ce3Var.B0(0);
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
                il2 il2Var = (il2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (ir2) il2Var.b;
                    }
                    return (lr2) il2Var.d;
                }
                return (hr2) il2Var.c;
            case 1:
                qt2 qt2Var = (qt2) obj;
                if (i == 2) {
                    return qt2Var.v1;
                }
                if (i == 0) {
                    return qt2Var.t1;
                }
                return qt2Var.u1;
            case 2:
                fe3 fe3Var = (fe3) obj;
                ce3 ce3Var = new ce3(fe3Var, fe3Var.getParentActivity());
                fe3Var.e.add(ce3Var);
                return ce3Var;
            case 3:
                return (View) ((xy7) obj).l1.get(i);
            default:
                dl8 dl8Var = (dl8) obj;
                if (i == 1) {
                    return dl8Var.h;
                }
                if (i == 0) {
                    return dl8Var.n;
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
                if (!((qt2) obj).G1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((xy7) obj).l1.size();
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
                        return xo6.M0(2131747231, null).toUpperCase();
                    }
                    return xo6.M0(2131747230, null).toUpperCase();
                }
                return xo6.M0(2131747225, null).toUpperCase();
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
                            return xo6.M0(2131747926, null);
                        }
                        return xo6.M0(2131747924, null);
                    }
                    return xo6.M0(2131747927, null);
                }
                return xo6.M0(2131747928, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((qt2) this.b).G1 || i == 2) {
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
