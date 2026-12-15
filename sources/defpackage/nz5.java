package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nz5 extends zf9 {
    public final uz5 c;

    public nz5(uz5 uz5Var) {
        this.c = uz5Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        uz5 uz5Var = this.c;
        if (uz5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) uz5Var.d2.get(i - uz5Var.O1);
            boolean D = ri3.D(dialog.id);
            int i2 = uz5Var.a;
            if (D) {
                return ij7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return ij7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) uz5Var.U1.get(i - uz5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        uz5 uz5Var = this.c;
        if (i == uz5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= uz5Var.O1 && i < uz5Var.P1) {
            return 3;
        }
        if (i == uz5Var.R1) {
            return 4;
        }
        if (i == uz5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                hj5 hj5Var = (hj5) view;
                TLObject E = E(i);
                Object object = hj5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                uz5 uz5Var = this.c;
                boolean z3 = false;
                if (i != uz5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                hj5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    ro6 ro6Var = uz5Var.J1;
                    if (ro6Var != null && ro6Var.h(j2) >= 0) {
                        hj5Var.c(true, false);
                        hj5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (uz5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    hj5Var.c(z2, z3);
                    hj5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        zp6 zp6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            uz5 uz5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        zp6 zp6Var2 = new zp6(context, null);
                        zp6Var2.b(2131232213, 7, fi6.M0(2131742944, null), true);
                        int i2 = vxb.h5;
                        zp6Var2.a(i2, i2);
                        zp6Var = zp6Var2;
                    } else {
                        wi5 wi5Var = new wi5(context, null, 0, null, (byte) 1);
                        wi5Var.setLayoutParams(new ng9(-1, -1));
                        wi5Var.e.setVisibility(8);
                        ex3 ex3Var = uz5Var.c2;
                        hza hzaVar = wi5Var.d;
                        if (ex3Var != null) {
                            hzaVar.setText(fi6.M0(2131750685, null));
                        } else {
                            hzaVar.setText(fi6.M0(2131747869, null));
                        }
                        wi5Var.setAnimateLayoutChange(true);
                        zp6Var = wi5Var;
                    }
                } else {
                    zp6Var = new View(context);
                }
                return new bh9(zp6Var);
            }
            if (uz5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new hj5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 17, context, this);
        }
        zp6Var = wbVar;
        return new bh9(zp6Var);
    }
}
