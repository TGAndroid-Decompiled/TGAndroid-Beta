package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e06 extends ai9 {
    public final k06 c;

    public e06(k06 k06Var) {
        this.c = k06Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        k06 k06Var = this.c;
        if (k06Var.c2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) k06Var.d2.get(i - k06Var.O1);
            boolean D = qi3.D(dialog.id);
            int i2 = k06Var.a;
            if (D) {
                return pk7.u1(i2).Z1(Long.valueOf(dialog.id));
            }
            return pk7.u1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) k06Var.U1.get(i - k06Var.O1);
    }

    @Override
    public final int b() {
        return this.c.S1;
    }

    @Override
    public final int d(int i) {
        k06 k06Var = this.c;
        if (i == k06Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= k06Var.O1 && i < k06Var.P1) {
            return 3;
        }
        if (i == k06Var.R1) {
            return 4;
        }
        if (i == k06Var.Q1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                xj5 xj5Var = (xj5) view;
                TLObject E = E(i);
                Object object = xj5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                k06 k06Var = this.c;
                boolean z3 = false;
                if (i != k06Var.P1) {
                    z = true;
                } else {
                    z = false;
                }
                xj5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    kp6 kp6Var = k06Var.J1;
                    if (kp6Var != null && kp6Var.h(j2) >= 0) {
                        xj5Var.c(true, false);
                        xj5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (k06Var.V1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    xj5Var.c(z2, z3);
                    xj5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        uq6 uq6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            k06 k06Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        uq6 uq6Var2 = new uq6(context, null);
                        uq6Var2.b(2131232217, 7, wi6.M0(2131742863, null), true);
                        int i2 = p0c.h5;
                        uq6Var2.a(i2, i2);
                        uq6Var = uq6Var2;
                    } else {
                        mj5 mj5Var = new mj5(context, null, 0, null, (byte) 1);
                        mj5Var.setLayoutParams(new oi9(-1, -1));
                        mj5Var.e.setVisibility(8);
                        dx3 dx3Var = k06Var.c2;
                        j1b j1bVar = mj5Var.d;
                        if (dx3Var != null) {
                            j1bVar.setText(wi6.M0(2131750682, null));
                        } else {
                            j1bVar.setText(wi6.M0(2131747820, null));
                        }
                        mj5Var.setAnimateLayoutChange(true);
                        uq6Var = mj5Var;
                    }
                } else {
                    uq6Var = new View(context);
                }
                return new cj9(uq6Var);
            }
            if (k06Var.c2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new xj5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 17, context, this);
        }
        uq6Var = wbVar;
        return new cj9(uq6Var);
    }
}
