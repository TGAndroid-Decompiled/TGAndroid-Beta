package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class av5 extends t99 {
    public final gv5 c;

    public av5(gv5 gv5Var) {
        this.c = gv5Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        gv5 gv5Var = this.c;
        if (gv5Var.g2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) gv5Var.h2.get(i - gv5Var.S1);
            boolean D = fh3.D(dialog.id);
            int i2 = gv5Var.a;
            if (D) {
                return ye7.t1(i2).Y1(Long.valueOf(dialog.id));
            }
            return ye7.t1(i2).N0(Long.valueOf(-dialog.id));
        }
        return (TLObject) gv5Var.Y1.get(i - gv5Var.S1);
    }

    @Override
    public final int b() {
        return this.c.W1;
    }

    @Override
    public final int d(int i) {
        gv5 gv5Var = this.c;
        if (i == gv5Var.R1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= gv5Var.S1 && i < gv5Var.T1) {
            return 3;
        }
        if (i == gv5Var.V1) {
            return 4;
        }
        if (i == gv5Var.U1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                ue5 ue5Var = (ue5) view;
                TLObject E = E(i);
                Object object = ue5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                gv5 gv5Var = this.c;
                boolean z3 = false;
                if (i != gv5Var.T1) {
                    z = true;
                } else {
                    z = false;
                }
                ue5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    zj6 zj6Var = gv5Var.N1;
                    if (zj6Var != null && zj6Var.h(j2) >= 0) {
                        ue5Var.c(true, false);
                        ue5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (gv5Var.Z1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    ue5Var.c(z2, z3);
                    ue5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View tbVar;
        il6 il6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            gv5 gv5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        il6 il6Var2 = new il6(context);
                        il6Var2.b(2131232209, 7, nd6.M0(2131743010, null), true);
                        int i2 = brb.n5;
                        il6Var2.a(i2, i2);
                        il6Var = il6Var2;
                    } else {
                        ie5 ie5Var = new ie5(context, null, 0, null, (byte) 1);
                        ie5Var.setLayoutParams(new ja9(-1, -1));
                        ie5Var.e.setVisibility(8);
                        ks3 ks3Var = gv5Var.g2;
                        osa osaVar = ie5Var.d;
                        if (ks3Var != null) {
                            osaVar.setText(nd6.M0(2131750659, null));
                        } else {
                            osaVar.setText(nd6.M0(2131747922, null));
                        }
                        ie5Var.setAnimateLayoutChange(true);
                        il6Var = ie5Var;
                    }
                } else {
                    il6Var = new View(context);
                }
                return new xa9(il6Var);
            }
            if (gv5Var.g2 != null) {
                z = true;
            } else {
                z = false;
            }
            tbVar = new ue5(context, 1, 0, z);
        } else {
            tbVar = new tb((byte) 17, context, this);
        }
        il6Var = tbVar;
        return new xa9(il6Var);
    }
}
