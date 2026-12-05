package defpackage;

import android.view.View;
public final class do2 extends dqc {
    public final byte a;
    public final Object b;

    public do2(Object obj, byte b) {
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
                ((mq2) view).getClass();
                return;
            case 2:
                wa3 wa3Var = (wa3) view;
                wa3Var.g3 = i;
                wa3Var.n3.clear();
                if (wa3Var.F1(6) + wa3Var.H1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                wa3Var.u3 = z;
                wa3Var.I1();
                wa3Var.J1(false);
                wa3Var.z0(0);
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
                hi2 hi2Var = (hi2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (go2) hi2Var.b;
                    }
                    return (jo2) hi2Var.d;
                }
                return (fo2) hi2Var.c;
            case 1:
                oq2 oq2Var = (oq2) obj;
                if (i == 2) {
                    return oq2Var.s1;
                }
                if (i == 0) {
                    return oq2Var.q1;
                }
                return oq2Var.r1;
            case 2:
                za3 za3Var = (za3) obj;
                wa3 wa3Var = new wa3(za3Var, za3Var.getParentActivity());
                za3Var.e.add(wa3Var);
                return wa3Var;
            case 3:
                return (View) ((gp7) obj).i1.get(i);
            default:
                pa8 pa8Var = (pa8) obj;
                if (i == 1) {
                    return pa8Var.h;
                }
                if (i == 0) {
                    return pa8Var.n;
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
                if (!((oq2) obj).D1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((gp7) obj).i1.size();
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
                        return ag6.M0(2131747343, null).toUpperCase();
                    }
                    return ag6.M0(2131747342, null).toUpperCase();
                }
                return ag6.M0(2131747337, null).toUpperCase();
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
                            return ag6.M0(2131748038, null);
                        }
                        return ag6.M0(2131748036, null);
                    }
                    return ag6.M0(2131748039, null);
                }
                return ag6.M0(2131748040, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((oq2) this.b).D1 || i == 2) {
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
