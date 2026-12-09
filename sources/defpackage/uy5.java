package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uy5 extends gf9 {
    public final az5 c;

    public uy5(az5 az5Var) {
        this.c = az5Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        az5 az5Var = this.c;
        if (az5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) az5Var.d2.get(i - az5Var.O1);
            boolean D = gi3.D(dialog.id);
            int i2 = az5Var.a;
            if (D) {
                return xi7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return xi7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) az5Var.U1.get(i - az5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        az5 az5Var = this.c;
        if (i == az5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= az5Var.O1 && i < az5Var.P1) {
            return 3;
        }
        if (i == az5Var.R1) {
            return 4;
        }
        if (i == az5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                ni5 ni5Var = (ni5) view;
                TLObject E = E(i);
                Object object = ni5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                az5 az5Var = this.c;
                boolean z3 = false;
                if (i != az5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                ni5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    wn6 wn6Var = az5Var.J1;
                    if (wn6Var != null && wn6Var.h(j2) >= 0) {
                        ni5Var.c(true, false);
                        ni5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (az5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    ni5Var.c(z2, z3);
                    ni5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        gp6 gp6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            az5 az5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        gp6 gp6Var2 = new gp6(context, null);
                        gp6Var2.b(2131232213, 7, kh6.M0(2131742975, null), true);
                        int i2 = nwb.n5;
                        gp6Var2.a(i2, i2);
                        gp6Var = gp6Var2;
                    } else {
                        bi5 bi5Var = new bi5(context, null, 0, null, (byte) 1);
                        bi5Var.setLayoutParams(new uf9(-1, -1));
                        bi5Var.e.setVisibility(8);
                        nw3 nw3Var = az5Var.c2;
                        dya dyaVar = bi5Var.d;
                        if (nw3Var != null) {
                            dyaVar.setText(kh6.M0(2131750684, null));
                        } else {
                            dyaVar.setText(kh6.M0(2131747893, null));
                        }
                        bi5Var.setAnimateLayoutChange(true);
                        gp6Var = bi5Var;
                    }
                } else {
                    gp6Var = new View(context);
                }
                return new ig9(gp6Var);
            }
            if (az5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new ni5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 17, context, this);
        }
        gp6Var = wbVar;
        return new ig9(gp6Var);
    }
}
