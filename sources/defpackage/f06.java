package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class f06 extends jf9 {
    public final k06 c;

    public f06(k06 k06Var) {
        this.c = k06Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        k06 k06Var = this.c;
        if (k06Var.f2 != null) {
            yxb yxbVar = (yxb) k06Var.g2.get(i - k06Var.R1);
            boolean D = fj3.D(yxbVar.id);
            int i2 = k06Var.a;
            if (D) {
                return gj7.w1(i2).b2(Long.valueOf(yxbVar.id));
            }
            return gj7.w1(i2).O0(Long.valueOf(-yxbVar.id));
        }
        return (TLObject) k06Var.X1.get(i - k06Var.R1);
    }

    @Override
    public final int b() {
        return this.c.V1;
    }

    @Override
    public final int d(int i) {
        k06 k06Var = this.c;
        if (i == k06Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= k06Var.R1 && i < k06Var.S1) {
            return 3;
        }
        if (i == k06Var.U1) {
            return 4;
        }
        if (i == k06Var.T1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                qj5 qj5Var = (qj5) view;
                TLObject E = E(i);
                Object object = qj5Var.getObject();
                if (object instanceof qzc) {
                    j = ((qzc) object).id;
                } else if (object instanceof tub) {
                    j = -((tub) object).id;
                } else {
                    j = 0;
                }
                k06 k06Var = this.c;
                boolean z3 = false;
                if (i != k06Var.S1) {
                    z = true;
                } else {
                    z = false;
                }
                qj5Var.e(E, null, null, z);
                if (E instanceof qzc) {
                    j2 = ((qzc) E).id;
                } else if (E instanceof tub) {
                    j2 = -((tub) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    xo6 xo6Var = k06Var.M1;
                    if (xo6Var != null && xo6Var.h(j2) >= 0) {
                        qj5Var.c(true, false);
                        qj5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (k06Var.Y1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    qj5Var.c(z2, z3);
                    qj5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View ubVar;
        gq6 gq6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            k06 k06Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        gq6 gq6Var2 = new gq6(context, null);
                        gq6Var2.b(2131232218, 7, ki6.M0(2131742835, null), true);
                        int i2 = aje.h5;
                        gq6Var2.a(i2, i2);
                        gq6Var = gq6Var2;
                    } else {
                        gj5 gj5Var = new gj5(context, null, 0, null, (byte) 1);
                        gj5Var.setLayoutParams(new wf9(-1, -1));
                        gj5Var.e.setVisibility(8);
                        tu3 tu3Var = k06Var.f2;
                        vxa vxaVar = gj5Var.d;
                        if (tu3Var != null) {
                            vxaVar.setText(ki6.M0(2131750649, null));
                        } else {
                            vxaVar.setText(ki6.M0(2131747792, null));
                        }
                        gj5Var.setAnimateLayoutChange(true);
                        gq6Var = gj5Var;
                    }
                } else {
                    gq6Var = new View(context);
                }
                return new kg9(gq6Var);
            }
            if (k06Var.f2 != null) {
                z = true;
            } else {
                z = false;
            }
            ubVar = new qj5(context, 1, 0, z);
        } else {
            ubVar = new ub((byte) 18, context, this);
        }
        gq6Var = ubVar;
        return new kg9(gq6Var);
    }
}
