package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ry5 extends xe9 {
    public final yy5 c;

    public ry5(yy5 yy5Var) {
        this.c = yy5Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        yy5 yy5Var = this.c;
        if (yy5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) yy5Var.d2.get(i - yy5Var.O1);
            boolean D = fi3.D(dialog.id);
            int i2 = yy5Var.a;
            if (D) {
                return li7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return li7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) yy5Var.U1.get(i - yy5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        yy5 yy5Var = this.c;
        if (i == yy5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= yy5Var.O1 && i < yy5Var.P1) {
            return 3;
        }
        if (i == yy5Var.R1) {
            return 4;
        }
        if (i == yy5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                mi5 mi5Var = (mi5) view;
                TLObject E = E(i);
                Object object = mi5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                yy5 yy5Var = this.c;
                boolean z3 = false;
                if (i != yy5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                mi5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    vn6 vn6Var = yy5Var.J1;
                    if (vn6Var != null && vn6Var.h(j2) >= 0) {
                        mi5Var.c(true, false);
                        mi5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (yy5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    mi5Var.c(z2, z3);
                    mi5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View vbVar;
        fp6 fp6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            yy5 yy5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        fp6 fp6Var2 = new fp6(context, null);
                        fp6Var2.b(2131232213, 7, jh6.M0(2131742961, null), true);
                        int i2 = jwb.n5;
                        fp6Var2.a(i2, i2);
                        fp6Var = fp6Var2;
                    } else {
                        bi5 bi5Var = new bi5(context, null, 0, null, (byte) 1);
                        bi5Var.setLayoutParams(new lf9(-1, -1));
                        bi5Var.e.setVisibility(8);
                        lw3 lw3Var = yy5Var.c2;
                        xxa xxaVar = bi5Var.d;
                        if (lw3Var != null) {
                            xxaVar.setText(jh6.M0(2131750685, null));
                        } else {
                            xxaVar.setText(jh6.M0(2131747885, null));
                        }
                        bi5Var.setAnimateLayoutChange(true);
                        fp6Var = bi5Var;
                    }
                } else {
                    fp6Var = new View(context);
                }
                return new zf9(fp6Var);
            }
            if (yy5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            vbVar = new mi5(context, 1, 0, z);
        } else {
            vbVar = new vb((byte) 17, context, this);
        }
        fp6Var = vbVar;
        return new zf9(fp6Var);
    }
}
