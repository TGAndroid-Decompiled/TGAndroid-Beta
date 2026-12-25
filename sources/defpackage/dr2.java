package defpackage;

import android.view.View;
public final class dr2 extends g4d {
    public final byte a;
    public final Object b;

    public dr2(Object obj, byte b) {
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
                ((mt2) view).getClass();
                return;
            case 2:
                ae3 ae3Var = (ae3) view;
                ae3Var.j3 = i;
                ae3Var.q3.clear();
                if (ae3Var.I1(6) + ae3Var.K1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                ae3Var.x3 = z;
                ae3Var.L1();
                ae3Var.M1(false);
                ae3Var.B0(0);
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
                gl2 gl2Var = (gl2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (gr2) gl2Var.b;
                    }
                    return (jr2) gl2Var.d;
                }
                return (fr2) gl2Var.c;
            case 1:
                ot2 ot2Var = (ot2) obj;
                if (i == 2) {
                    return ot2Var.v1;
                }
                if (i == 0) {
                    return ot2Var.t1;
                }
                return ot2Var.u1;
            case 2:
                de3 de3Var = (de3) obj;
                ae3 ae3Var = new ae3(de3Var, de3Var.getParentActivity());
                de3Var.e.add(ae3Var);
                return ae3Var;
            case 3:
                return (View) ((jy7) obj).l1.get(i);
            default:
                ck8 ck8Var = (ck8) obj;
                if (i == 1) {
                    return ck8Var.h;
                }
                if (i == 0) {
                    return ck8Var.n;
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
                if (!((ot2) obj).G1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((jy7) obj).l1.size();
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
                        return uo6.M0(2131747234, null).toUpperCase();
                    }
                    return uo6.M0(2131747233, null).toUpperCase();
                }
                return uo6.M0(2131747228, null).toUpperCase();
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
                            return uo6.M0(2131747929, null);
                        }
                        return uo6.M0(2131747927, null);
                    }
                    return uo6.M0(2131747930, null);
                }
                return uo6.M0(2131747931, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((ot2) this.b).G1 || i == 2) {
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
