package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sz5 extends fg9 {
    public final zz5 c;

    public sz5(zz5 zz5Var) {
        this.c = zz5Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        zz5 zz5Var = this.c;
        if (zz5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) zz5Var.d2.get(i - zz5Var.O1);
            boolean D = si3.D(dialog.id);
            int i2 = zz5Var.a;
            if (D) {
                return oj7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return oj7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) zz5Var.U1.get(i - zz5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        zz5 zz5Var = this.c;
        if (i == zz5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= zz5Var.O1 && i < zz5Var.P1) {
            return 3;
        }
        if (i == zz5Var.R1) {
            return 4;
        }
        if (i == zz5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                mj5 mj5Var = (mj5) view;
                TLObject E = E(i);
                Object object = mj5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                zz5 zz5Var = this.c;
                boolean z3 = false;
                if (i != zz5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                mj5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    wo6 wo6Var = zz5Var.J1;
                    if (wo6Var != null && wo6Var.h(j2) >= 0) {
                        mj5Var.c(true, false);
                        mj5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (zz5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    mj5Var.c(z2, z3);
                    mj5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        eq6 eq6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            zz5 zz5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        eq6 eq6Var2 = new eq6(context, null);
                        eq6Var2.b(2131232213, 7, ki6.M0(2131742944, null), true);
                        int i2 = gyb.h5;
                        eq6Var2.a(i2, i2);
                        eq6Var = eq6Var2;
                    } else {
                        bj5 bj5Var = new bj5(context, null, 0, null, (byte) 1);
                        bj5Var.setLayoutParams(new tg9(-1, -1));
                        bj5Var.e.setVisibility(8);
                        hx3 hx3Var = zz5Var.c2;
                        nza nzaVar = bj5Var.d;
                        if (hx3Var != null) {
                            nzaVar.setText(ki6.M0(2131750685, null));
                        } else {
                            nzaVar.setText(ki6.M0(2131747869, null));
                        }
                        bj5Var.setAnimateLayoutChange(true);
                        eq6Var = bj5Var;
                    }
                } else {
                    eq6Var = new View(context);
                }
                return new hh9(eq6Var);
            }
            if (zz5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new mj5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 17, context, this);
        }
        eq6Var = wbVar;
        return new hh9(eq6Var);
    }
}
