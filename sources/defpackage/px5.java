package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class px5 extends be9 {
    public final vx5 c;

    public px5(vx5 vx5Var) {
        this.c = vx5Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        vx5 vx5Var = this.c;
        if (vx5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) vx5Var.d2.get(i - vx5Var.O1);
            boolean D = ai3.D(dialog.id);
            int i2 = vx5Var.a;
            if (D) {
                return qh7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return qh7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) vx5Var.U1.get(i - vx5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        vx5 vx5Var = this.c;
        if (i == vx5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= vx5Var.O1 && i < vx5Var.P1) {
            return 3;
        }
        if (i == vx5Var.R1) {
            return 4;
        }
        if (i == vx5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                jh5 jh5Var = (jh5) view;
                TLObject E = E(i);
                Object object = jh5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                vx5 vx5Var = this.c;
                boolean z3 = false;
                if (i != vx5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                jh5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    qm6 qm6Var = vx5Var.J1;
                    if (qm6Var != null && qm6Var.h(j2) >= 0) {
                        jh5Var.c(true, false);
                        jh5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (vx5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    jh5Var.c(z2, z3);
                    jh5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View vbVar;
        zn6 zn6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            vx5 vx5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        zn6 zn6Var2 = new zn6(context, null);
                        zn6Var2.b(2131232211, 7, fg6.M0(2131742984, null), true);
                        int i2 = svb.n5;
                        zn6Var2.a(i2, i2);
                        zn6Var = zn6Var2;
                    } else {
                        xg5 xg5Var = new xg5(context, null, 0, null, (byte) 1);
                        xg5Var.setLayoutParams(new qe9(-1, -1));
                        xg5Var.e.setVisibility(8);
                        ow3 ow3Var = vx5Var.c2;
                        hxa hxaVar = xg5Var.d;
                        if (ow3Var != null) {
                            hxaVar.setText(fg6.M0(2131750684, null));
                        } else {
                            hxaVar.setText(fg6.M0(2131747902, null));
                        }
                        xg5Var.setAnimateLayoutChange(true);
                        zn6Var = xg5Var;
                    }
                } else {
                    zn6Var = new View(context);
                }
                return new ef9(zn6Var);
            }
            if (vx5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            vbVar = new jh5(context, 1, 0, z);
        } else {
            vbVar = new vb((byte) 17, context, this);
        }
        zn6Var = vbVar;
        return new ef9(zn6Var);
    }
}
