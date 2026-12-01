package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hw5 extends sb9 {
    public final nw5 c;

    public hw5(nw5 nw5Var) {
        this.c = nw5Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        nw5 nw5Var = this.c;
        if (nw5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) nw5Var.d2.get(i - nw5Var.O1);
            boolean D = bh3.D(dialog.id);
            int i2 = nw5Var.a;
            if (D) {
                return fg7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return fg7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) nw5Var.U1.get(i - nw5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        nw5 nw5Var = this.c;
        if (i == nw5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= nw5Var.O1 && i < nw5Var.P1) {
            return 3;
        }
        if (i == nw5Var.R1) {
            return 4;
        }
        if (i == nw5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                bg5 bg5Var = (bg5) view;
                TLObject E = E(i);
                Object object = bg5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                nw5 nw5Var = this.c;
                boolean z3 = false;
                if (i != nw5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                bg5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    gl6 gl6Var = nw5Var.J1;
                    if (gl6Var != null && gl6Var.h(j2) >= 0) {
                        bg5Var.c(true, false);
                        bg5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (nw5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    bg5Var.c(z2, z3);
                    bg5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View sbVar;
        pm6 pm6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            nw5 nw5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        pm6 pm6Var2 = new pm6(context);
                        pm6Var2.b(2131232211, 7, ve6.M0(2131743034, null), true);
                        int i2 = ctb.n5;
                        pm6Var2.a(i2, i2);
                        pm6Var = pm6Var2;
                    } else {
                        pf5 pf5Var = new pf5(context, null, 0, null, (byte) 1);
                        pf5Var.setLayoutParams(new kc9(-1, -1));
                        pf5Var.e.setVisibility(8);
                        pv3 pv3Var = nw5Var.c2;
                        rua ruaVar = pf5Var.d;
                        if (pv3Var != null) {
                            ruaVar.setText(ve6.M0(2131750683, null));
                        } else {
                            ruaVar.setText(ve6.M0(2131747946, null));
                        }
                        pf5Var.setAnimateLayoutChange(true);
                        pm6Var = pf5Var;
                    }
                } else {
                    pm6Var = new View(context);
                }
                return new yc9(pm6Var);
            }
            if (nw5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            sbVar = new bg5(context, 1, 0, z);
        } else {
            sbVar = new sb((byte) 17, context, this);
        }
        pm6Var = sbVar;
        return new yc9(pm6Var);
    }
}
