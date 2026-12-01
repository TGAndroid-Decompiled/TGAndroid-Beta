package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gw5 extends pb9 {
    public final mw5 c;

    public gw5(mw5 mw5Var) {
        this.c = mw5Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        mw5 mw5Var = this.c;
        if (mw5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) mw5Var.d2.get(i - mw5Var.O1);
            boolean D = bh3.D(dialog.id);
            int i2 = mw5Var.a;
            if (D) {
                return fg7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return fg7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) mw5Var.U1.get(i - mw5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        mw5 mw5Var = this.c;
        if (i == mw5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= mw5Var.O1 && i < mw5Var.P1) {
            return 3;
        }
        if (i == mw5Var.R1) {
            return 4;
        }
        if (i == mw5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                ag5 ag5Var = (ag5) view;
                TLObject E = E(i);
                Object object = ag5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                mw5 mw5Var = this.c;
                boolean z3 = false;
                if (i != mw5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                ag5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    fl6 fl6Var = mw5Var.J1;
                    if (fl6Var != null && fl6Var.h(j2) >= 0) {
                        ag5Var.c(true, false);
                        ag5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (mw5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    ag5Var.c(z2, z3);
                    ag5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View sbVar;
        om6 om6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            mw5 mw5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        om6 om6Var2 = new om6(context);
                        om6Var2.b(2131232211, 7, ue6.M0(2131743034, null), true);
                        int i2 = zsb.n5;
                        om6Var2.a(i2, i2);
                        om6Var = om6Var2;
                    } else {
                        of5 of5Var = new of5(context, null, 0, null, (byte) 1);
                        of5Var.setLayoutParams(new hc9(-1, -1));
                        of5Var.e.setVisibility(8);
                        ov3 ov3Var = mw5Var.c2;
                        oua ouaVar = of5Var.d;
                        if (ov3Var != null) {
                            ouaVar.setText(ue6.M0(2131750683, null));
                        } else {
                            ouaVar.setText(ue6.M0(2131747946, null));
                        }
                        of5Var.setAnimateLayoutChange(true);
                        om6Var = of5Var;
                    }
                } else {
                    om6Var = new View(context);
                }
                return new vc9(om6Var);
            }
            if (mw5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            sbVar = new ag5(context, 1, 0, z);
        } else {
            sbVar = new sb((byte) 17, context, this);
        }
        om6Var = sbVar;
        return new vc9(om6Var);
    }
}
