package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iv5 extends qa9 {
    public final ov5 c;

    public iv5(ov5 ov5Var) {
        this.c = ov5Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        ov5 ov5Var = this.c;
        if (ov5Var.g2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ov5Var.h2.get(i - ov5Var.S1);
            boolean D = ig3.D(dialog.id);
            int i2 = ov5Var.a;
            if (D) {
                return ef7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return ef7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) ov5Var.Y1.get(i - ov5Var.S1);
    }

    @Override
    public final int b() {
        return this.c.W1;
    }

    @Override
    public final int d(int i) {
        ov5 ov5Var = this.c;
        if (i == ov5Var.R1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= ov5Var.S1 && i < ov5Var.T1) {
            return 3;
        }
        if (i == ov5Var.V1) {
            return 4;
        }
        if (i == ov5Var.U1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                df5 df5Var = (df5) view;
                TLObject E = E(i);
                Object object = df5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                ov5 ov5Var = this.c;
                boolean z3 = false;
                if (i != ov5Var.T1) {
                    z = true;
                } else {
                    z = false;
                }
                df5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    ik6 ik6Var = ov5Var.N1;
                    if (ik6Var != null && ik6Var.h(j2) >= 0) {
                        df5Var.c(true, false);
                        df5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (ov5Var.Z1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    df5Var.c(z2, z3);
                    df5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View tbVar;
        rl6 rl6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            ov5 ov5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        rl6 rl6Var2 = new rl6(context);
                        rl6Var2.b(2131232211, 7, xd6.M0(2131743034, null), true);
                        int i2 = xrb.n5;
                        rl6Var2.a(i2, i2);
                        rl6Var = rl6Var2;
                    } else {
                        qe5 qe5Var = new qe5(context, null, 0, null, (byte) 1);
                        qe5Var.setLayoutParams(new gb9(-1, -1));
                        qe5Var.e.setVisibility(8);
                        yu3 yu3Var = ov5Var.g2;
                        nta ntaVar = qe5Var.d;
                        if (yu3Var != null) {
                            ntaVar.setText(xd6.M0(2131750683, null));
                        } else {
                            ntaVar.setText(xd6.M0(2131747946, null));
                        }
                        qe5Var.setAnimateLayoutChange(true);
                        rl6Var = qe5Var;
                    }
                } else {
                    rl6Var = new View(context);
                }
                return new ub9(rl6Var);
            }
            if (ov5Var.g2 != null) {
                z = true;
            } else {
                z = false;
            }
            tbVar = new df5(context, 1, 0, z);
        } else {
            tbVar = new tb((byte) 17, context, this);
        }
        rl6Var = tbVar;
        return new ub9(rl6Var);
    }
}
