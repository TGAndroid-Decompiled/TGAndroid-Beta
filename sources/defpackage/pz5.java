package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pz5 extends cg9 {
    public final wz5 c;

    public pz5(wz5 wz5Var) {
        this.c = wz5Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        wz5 wz5Var = this.c;
        if (wz5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) wz5Var.d2.get(i - wz5Var.O1);
            boolean D = si3.D(dialog.id);
            int i2 = wz5Var.a;
            if (D) {
                return lj7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return lj7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) wz5Var.U1.get(i - wz5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        wz5 wz5Var = this.c;
        if (i == wz5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= wz5Var.O1 && i < wz5Var.P1) {
            return 3;
        }
        if (i == wz5Var.R1) {
            return 4;
        }
        if (i == wz5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                jj5 jj5Var = (jj5) view;
                TLObject E = E(i);
                Object object = jj5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                wz5 wz5Var = this.c;
                boolean z3 = false;
                if (i != wz5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                jj5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    to6 to6Var = wz5Var.J1;
                    if (to6Var != null && to6Var.h(j2) >= 0) {
                        jj5Var.c(true, false);
                        jj5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (wz5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    jj5Var.c(z2, z3);
                    jj5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        bq6 bq6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            wz5 wz5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        bq6 bq6Var2 = new bq6(context, null);
                        bq6Var2.b(2131232213, 7, hi6.M0(2131742944, null), true);
                        int i2 = cyb.h5;
                        bq6Var2.a(i2, i2);
                        bq6Var = bq6Var2;
                    } else {
                        yi5 yi5Var = new yi5(context, null, 0, null, (byte) 1);
                        yi5Var.setLayoutParams(new qg9(-1, -1));
                        yi5Var.e.setVisibility(8);
                        gx3 gx3Var = wz5Var.c2;
                        kza kzaVar = yi5Var.d;
                        if (gx3Var != null) {
                            kzaVar.setText(hi6.M0(2131750685, null));
                        } else {
                            kzaVar.setText(hi6.M0(2131747869, null));
                        }
                        yi5Var.setAnimateLayoutChange(true);
                        bq6Var = yi5Var;
                    }
                } else {
                    bq6Var = new View(context);
                }
                return new eh9(bq6Var);
            }
            if (wz5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new jj5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 17, context, this);
        }
        bq6Var = wbVar;
        return new eh9(bq6Var);
    }
}
