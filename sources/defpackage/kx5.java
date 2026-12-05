package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kx5 extends sd9 {
    public final qx5 c;

    public kx5(qx5 qx5Var) {
        this.c = qx5Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        qx5 qx5Var = this.c;
        if (qx5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) qx5Var.d2.get(i - qx5Var.O1);
            boolean D = uh3.D(dialog.id);
            int i2 = qx5Var.a;
            if (D) {
                return kh7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return kh7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) qx5Var.U1.get(i - qx5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        qx5 qx5Var = this.c;
        if (i == qx5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= qx5Var.O1 && i < qx5Var.P1) {
            return 3;
        }
        if (i == qx5Var.R1) {
            return 4;
        }
        if (i == qx5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                dh5 dh5Var = (dh5) view;
                TLObject E = E(i);
                Object object = dh5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                qx5 qx5Var = this.c;
                boolean z3 = false;
                if (i != qx5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                dh5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    lm6 lm6Var = qx5Var.J1;
                    if (lm6Var != null && lm6Var.h(j2) >= 0) {
                        dh5Var.c(true, false);
                        dh5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (qx5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    dh5Var.c(z2, z3);
                    dh5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View tbVar;
        tn6 tn6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            qx5 qx5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        tn6 tn6Var2 = new tn6(context);
                        tn6Var2.b(2131232211, 7, ag6.M0(2131742983, null), true);
                        int i2 = lvb.n5;
                        tn6Var2.a(i2, i2);
                        tn6Var = tn6Var2;
                    } else {
                        rg5 rg5Var = new rg5(context, null, 0, null, (byte) 1);
                        rg5Var.setLayoutParams(new ge9(-1, -1));
                        rg5Var.e.setVisibility(8);
                        kw3 kw3Var = qx5Var.c2;
                        ywa ywaVar = rg5Var.d;
                        if (kw3Var != null) {
                            ywaVar.setText(ag6.M0(2131750683, null));
                        } else {
                            ywaVar.setText(ag6.M0(2131747901, null));
                        }
                        rg5Var.setAnimateLayoutChange(true);
                        tn6Var = rg5Var;
                    }
                } else {
                    tn6Var = new View(context);
                }
                return new ue9(tn6Var);
            }
            if (qx5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            tbVar = new dh5(context, 1, 0, z);
        } else {
            tbVar = new tb((byte) 17, context, this);
        }
        tn6Var = tbVar;
        return new ue9(tn6Var);
    }
}
