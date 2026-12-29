package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class g06 extends bh9 {
    public final l06 c;

    public g06(l06 l06Var) {
        this.c = l06Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        l06 l06Var = this.c;
        if (l06Var.f2 != null) {
            g0c g0cVar = (g0c) l06Var.g2.get(i - l06Var.R1);
            boolean D = gj3.D(g0cVar.id);
            int i2 = l06Var.a;
            if (D) {
                return mk7.w1(i2).b2(Long.valueOf(g0cVar.id));
            }
            return mk7.w1(i2).O0(Long.valueOf(-g0cVar.id));
        }
        return (TLObject) l06Var.X1.get(i - l06Var.R1);
    }

    @Override
    public final int b() {
        return this.c.V1;
    }

    @Override
    public final int d(int i) {
        l06 l06Var = this.c;
        if (i == l06Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= l06Var.R1 && i < l06Var.S1) {
            return 3;
        }
        if (i == l06Var.U1) {
            return 4;
        }
        if (i == l06Var.T1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                sj5 sj5Var = (sj5) view;
                TLObject E = E(i);
                Object object = sj5Var.getObject();
                if (object instanceof k2d) {
                    j = ((k2d) object).id;
                } else if (object instanceof bxb) {
                    j = -((bxb) object).id;
                } else {
                    j = 0;
                }
                l06 l06Var = this.c;
                boolean z3 = false;
                if (i != l06Var.S1) {
                    z = true;
                } else {
                    z = false;
                }
                sj5Var.e(E, null, null, z);
                if (E instanceof k2d) {
                    j2 = ((k2d) E).id;
                } else if (E instanceof bxb) {
                    j2 = -((bxb) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    sp6 sp6Var = l06Var.M1;
                    if (sp6Var != null && sp6Var.h(j2) >= 0) {
                        sj5Var.c(true, false);
                        sj5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (l06Var.Y1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    sj5Var.c(z2, z3);
                    sj5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View ubVar;
        br6 br6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            l06 l06Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        br6 br6Var2 = new br6(context, null);
                        br6Var2.b(2131232218, 7, fj6.M0(2131742800, null), true);
                        int i2 = yle.h5;
                        br6Var2.a(i2, i2);
                        br6Var = br6Var2;
                    } else {
                        ij5 ij5Var = new ij5(context, null, 0, null, (byte) 1);
                        ij5Var.setLayoutParams(new oh9(-1, -1));
                        ij5Var.e.setVisibility(8);
                        uu3 uu3Var = l06Var.f2;
                        qza qzaVar = ij5Var.d;
                        if (uu3Var != null) {
                            qzaVar.setText(fj6.M0(2131750649, null));
                        } else {
                            qzaVar.setText(fj6.M0(2131747759, null));
                        }
                        ij5Var.setAnimateLayoutChange(true);
                        br6Var = ij5Var;
                    }
                } else {
                    br6Var = new View(context);
                }
                return new ci9(br6Var);
            }
            if (l06Var.f2 != null) {
                z = true;
            } else {
                z = false;
            }
            ubVar = new sj5(context, 1, 0, z);
        } else {
            ubVar = new ub((byte) 18, context, this);
        }
        br6Var = ubVar;
        return new ci9(br6Var);
    }
}
