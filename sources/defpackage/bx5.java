package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bx5 extends lc9 {
    public final hx5 c;

    public bx5(hx5 hx5Var) {
        this.c = hx5Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        hx5 hx5Var = this.c;
        if (hx5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) hx5Var.d2.get(i - hx5Var.O1);
            boolean D = uh3.D(dialog.id);
            int i2 = hx5Var.a;
            if (D) {
                return zg7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return zg7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) hx5Var.U1.get(i - hx5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        hx5 hx5Var = this.c;
        if (i == hx5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= hx5Var.O1 && i < hx5Var.P1) {
            return 3;
        }
        if (i == hx5Var.R1) {
            return 4;
        }
        if (i == hx5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                vg5 vg5Var = (vg5) view;
                TLObject E = E(i);
                Object object = vg5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                hx5 hx5Var = this.c;
                boolean z3 = false;
                if (i != hx5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                vg5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    am6 am6Var = hx5Var.J1;
                    if (am6Var != null && am6Var.h(j2) >= 0) {
                        vg5Var.c(true, false);
                        vg5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (hx5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    vg5Var.c(z2, z3);
                    vg5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View tbVar;
        in6 in6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            hx5 hx5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        in6 in6Var2 = new in6(context);
                        in6Var2.b(2131232211, 7, pf6.M0(2131743028, null), true);
                        int i2 = xtb.n5;
                        in6Var2.a(i2, i2);
                        in6Var = in6Var2;
                    } else {
                        jg5 jg5Var = new jg5(context, null, 0, null, (byte) 1);
                        jg5Var.setLayoutParams(new bd9(-1, -1));
                        jg5Var.e.setVisibility(8);
                        iw3 iw3Var = hx5Var.c2;
                        lva lvaVar = jg5Var.d;
                        if (iw3Var != null) {
                            lvaVar.setText(pf6.M0(2131750683, null));
                        } else {
                            lvaVar.setText(pf6.M0(2131747941, null));
                        }
                        jg5Var.setAnimateLayoutChange(true);
                        in6Var = jg5Var;
                    }
                } else {
                    in6Var = new View(context);
                }
                return new pd9(in6Var);
            }
            if (hx5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            tbVar = new vg5(context, 1, 0, z);
        } else {
            tbVar = new tb((byte) 17, context, this);
        }
        in6Var = tbVar;
        return new pd9(in6Var);
    }
}
