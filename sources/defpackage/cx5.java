package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cx5 extends lc9 {
    public final ix5 c;

    public cx5(ix5 ix5Var) {
        this.c = ix5Var;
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
        ix5 ix5Var = this.c;
        if (ix5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ix5Var.d2.get(i - ix5Var.O1);
            boolean D = vh3.D(dialog.id);
            int i2 = ix5Var.a;
            if (D) {
                return ah7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return ah7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) ix5Var.U1.get(i - ix5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        ix5 ix5Var = this.c;
        if (i == ix5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= ix5Var.O1 && i < ix5Var.P1) {
            return 3;
        }
        if (i == ix5Var.R1) {
            return 4;
        }
        if (i == ix5Var.Q1) {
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
                wg5 wg5Var = (wg5) view;
                TLObject E = E(i);
                Object object = wg5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                ix5 ix5Var = this.c;
                boolean z3 = false;
                if (i != ix5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                wg5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    bm6 bm6Var = ix5Var.J1;
                    if (bm6Var != null && bm6Var.h(j2) >= 0) {
                        wg5Var.c(true, false);
                        wg5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (ix5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    wg5Var.c(z2, z3);
                    wg5Var.setCheckBoxEnabled(true);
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
        jn6 jn6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            ix5 ix5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        jn6 jn6Var2 = new jn6(context);
                        jn6Var2.b(2131232211, 7, qf6.M0(2131743026, null), true);
                        int i2 = wtb.n5;
                        jn6Var2.a(i2, i2);
                        jn6Var = jn6Var2;
                    } else {
                        kg5 kg5Var = new kg5(context, null, 0, null, (byte) 1);
                        kg5Var.setLayoutParams(new bd9(-1, -1));
                        kg5Var.e.setVisibility(8);
                        jw3 jw3Var = ix5Var.c2;
                        lva lvaVar = kg5Var.d;
                        if (jw3Var != null) {
                            lvaVar.setText(qf6.M0(2131750683, null));
                        } else {
                            lvaVar.setText(qf6.M0(2131747941, null));
                        }
                        kg5Var.setAnimateLayoutChange(true);
                        jn6Var = kg5Var;
                    }
                } else {
                    jn6Var = new View(context);
                }
                return new pd9(jn6Var);
            }
            if (ix5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            tbVar = new wg5(context, 1, 0, z);
        } else {
            tbVar = new tb((byte) 17, context, this);
        }
        jn6Var = tbVar;
        return new pd9(jn6Var);
    }
}
