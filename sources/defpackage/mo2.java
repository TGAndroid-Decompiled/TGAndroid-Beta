package defpackage;

import android.view.View;
public final class mo2 extends erc {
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
                ((vq2) view).getClass();
                return;
            case 2:
                gb3 gb3Var = (gb3) view;
                gb3Var.h3 = i;
                gb3Var.o3.clear();
                if (gb3Var.G1(6) + gb3Var.I1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                gb3Var.v3 = z;
                gb3Var.J1();
                gb3Var.K1(false);
                gb3Var.z0(0);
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
                xq2 xq2Var = (xq2) obj;
                if (i == 2) {
                    return xq2Var.s1;
                }
                if (i == 0) {
                    return xq2Var.q1;
                }
                return xq2Var.r1;
            case 2:
                jb3 jb3Var = (jb3) obj;
                gb3 gb3Var = new gb3(jb3Var, jb3Var.getParentActivity());
                jb3Var.e.add(gb3Var);
                return gb3Var;
            case 3:
                return (View) ((uq7) obj).i1.get(i);
            default:
                bc8 bc8Var = (bc8) obj;
                if (i == 1) {
                    return bc8Var.h;
                }
                if (i == 0) {
                    return bc8Var.n;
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
                if (!((xq2) obj).D1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((uq7) obj).i1.size();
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
                        return kh6.M0(2131747335, null).toUpperCase();
                    }
                    return kh6.M0(2131747334, null).toUpperCase();
                }
                return kh6.M0(2131747329, null).toUpperCase();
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
                            return kh6.M0(2131748030, null);
                        }
                        return kh6.M0(2131748028, null);
                    }
                    return kh6.M0(2131748031, null);
                }
                return kh6.M0(2131748032, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((xq2) this.b).D1 || i == 2) {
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
