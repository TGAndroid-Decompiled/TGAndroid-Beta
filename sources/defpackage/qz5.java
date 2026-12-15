package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qz5 extends dg9 {
    public final xz5 c;

    public qz5(xz5 xz5Var) {
        this.c = xz5Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        xz5 xz5Var = this.c;
        if (xz5Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) xz5Var.d2.get(i - xz5Var.O1);
            boolean D = si3.D(dialog.id);
            int i2 = xz5Var.a;
            if (D) {
                return mj7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return mj7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) xz5Var.U1.get(i - xz5Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        xz5 xz5Var = this.c;
        if (i == xz5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= xz5Var.O1 && i < xz5Var.P1) {
            return 3;
        }
        if (i == xz5Var.R1) {
            return 4;
        }
        if (i == xz5Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                kj5 kj5Var = (kj5) view;
                TLObject E = E(i);
                Object object = kj5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                xz5 xz5Var = this.c;
                boolean z3 = false;
                if (i != xz5Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                kj5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    uo6 uo6Var = xz5Var.J1;
                    if (uo6Var != null && uo6Var.h(j2) >= 0) {
                        kj5Var.c(true, false);
                        kj5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (xz5Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    kj5Var.c(z2, z3);
                    kj5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        cq6 cq6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            xz5 xz5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        cq6 cq6Var2 = new cq6(context, null);
                        cq6Var2.b(2131232213, 7, ii6.M0(2131742944, null), true);
                        int i2 = eyb.h5;
                        cq6Var2.a(i2, i2);
                        cq6Var = cq6Var2;
                    } else {
                        zi5 zi5Var = new zi5(context, null, 0, null, (byte) 1);
                        zi5Var.setLayoutParams(new rg9(-1, -1));
                        zi5Var.e.setVisibility(8);
                        hx3 hx3Var = xz5Var.c2;
                        lza lzaVar = zi5Var.d;
                        if (hx3Var != null) {
                            lzaVar.setText(ii6.M0(2131750685, null));
                        } else {
                            lzaVar.setText(ii6.M0(2131747869, null));
                        }
                        zi5Var.setAnimateLayoutChange(true);
                        cq6Var = zi5Var;
                    }
                } else {
                    cq6Var = new View(context);
                }
                return new fh9(cq6Var);
            }
            if (xz5Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new kj5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 17, context, this);
        }
        cq6Var = wbVar;
        return new fh9(cq6Var);
    }
}
