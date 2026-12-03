package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ax5 extends kc9 {
    public final gx5 c;

    public ax5(gx5 gx5Var) {
        this.c = gx5Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        gx5 gx5Var = this.c;
        if (gx5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) gx5Var.d2.get(i - gx5Var.O1);
            boolean D = uh3.D(dialog.id);
            int i2 = gx5Var.a;
            if (D) {
                return yg7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return yg7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) gx5Var.U1.get(i - gx5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        gx5 gx5Var = this.c;
        if (i == gx5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= gx5Var.O1 && i < gx5Var.P1) {
            return 3;
        }
        if (i == gx5Var.R1) {
            return 4;
        }
        if (i == gx5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                ug5 ug5Var = (ug5) view;
                TLObject E = E(i);
                Object object = ug5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                gx5 gx5Var = this.c;
                boolean z3 = false;
                if (i != gx5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                ug5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    zl6 zl6Var = gx5Var.J1;
                    if (zl6Var != null && zl6Var.h(j2) >= 0) {
                        ug5Var.c(true, false);
                        ug5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (gx5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    ug5Var.c(z2, z3);
                    ug5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View tbVar;
        hn6 hn6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            gx5 gx5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        hn6 hn6Var2 = new hn6(context);
                        hn6Var2.b(2131232211, 7, of6.M0(2131743028, null), true);
                        int i2 = wtb.n5;
                        hn6Var2.a(i2, i2);
                        hn6Var = hn6Var2;
                    } else {
                        ig5 ig5Var = new ig5(context, null, 0, null, (byte) 1);
                        ig5Var.setLayoutParams(new ad9(-1, -1));
                        ig5Var.e.setVisibility(8);
                        iw3 iw3Var = gx5Var.c2;
                        kva kvaVar = ig5Var.d;
                        if (iw3Var != null) {
                            kvaVar.setText(of6.M0(2131750683, null));
                        } else {
                            kvaVar.setText(of6.M0(2131747941, null));
                        }
                        ig5Var.setAnimateLayoutChange(true);
                        hn6Var = ig5Var;
                    }
                } else {
                    hn6Var = new View(context);
                }
                return new od9(hn6Var);
            }
            if (gx5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            tbVar = new ug5(context, 1, 0, z);
        } else {
            tbVar = new tb((byte) 17, context, this);
        }
        hn6Var = tbVar;
        return new od9(hn6Var);
    }
}
