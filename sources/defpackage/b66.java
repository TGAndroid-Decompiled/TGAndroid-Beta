package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b66 extends tn9 {
    public final h66 c;

    public b66(h66 h66Var) {
        this.c = h66Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        h66 h66Var = this.c;
        if (h66Var.f2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) h66Var.g2.get(i - h66Var.R1);
            boolean D = im3.D(dialog.id);
            int i2 = h66Var.a;
            if (D) {
                return cq7.w1(i2).b2(Long.valueOf(dialog.id));
            }
            return cq7.w1(i2).O0(Long.valueOf(-dialog.id));
        }
        return (TLObject) h66Var.X1.get(i - h66Var.R1);
    }

    @Override
    public final int b() {
        return this.c.V1;
    }

    @Override
    public final int d(int i) {
        h66 h66Var = this.c;
        if (i == h66Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= h66Var.R1 && i < h66Var.S1) {
            return 3;
        }
        if (i == h66Var.U1) {
            return 4;
        }
        if (i == h66Var.T1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                ip5 ip5Var = (ip5) view;
                TLObject E = E(i);
                Object object = ip5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                h66 h66Var = this.c;
                boolean z3 = false;
                if (i != h66Var.S1) {
                    z = true;
                } else {
                    z = false;
                }
                ip5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    jv6 jv6Var = h66Var.M1;
                    if (jv6Var != null && jv6Var.h(j2) >= 0) {
                        ip5Var.c(true, false);
                        ip5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (h66Var.Y1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    ip5Var.c(z2, z3);
                    ip5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        sw6 sw6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            h66 h66Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        sw6 sw6Var2 = new sw6(context, null);
                        sw6Var2.b(2131232218, 7, uo6.M0(2131742835, null), true);
                        int i2 = d7c.h5;
                        sw6Var2.a(i2, i2);
                        sw6Var = sw6Var2;
                    } else {
                        xo5 xo5Var = new xo5(context, null, 0, null, (byte) 1);
                        xo5Var.setLayoutParams(new ho9(-1, -1));
                        xo5Var.e.setVisibility(8);
                        yx3 yx3Var = h66Var.f2;
                        f8b f8bVar = xo5Var.d;
                        if (yx3Var != null) {
                            f8bVar.setText(uo6.M0(2131750649, null));
                        } else {
                            f8bVar.setText(uo6.M0(2131747792, null));
                        }
                        xo5Var.setAnimateLayoutChange(true);
                        sw6Var = xo5Var;
                    }
                } else {
                    sw6Var = new View(context);
                }
                return new vo9(sw6Var);
            }
            if (h66Var.f2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new ip5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 17, context, this);
        }
        sw6Var = wbVar;
        return new vo9(sw6Var);
    }
}
