package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fu5 extends k99 {
    public final lu5 c;

    public fu5(lu5 lu5Var) {
        this.c = lu5Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        lu5 lu5Var = this.c;
        if (lu5Var.g2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) lu5Var.h2.get(i - lu5Var.S1);
            boolean D = fg3.D(dialog.id);
            int i2 = lu5Var.a;
            if (D) {
                return ce7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return ce7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) lu5Var.Y1.get(i - lu5Var.S1);
    }

    @Override
    public final int b() {
        return this.c.W1;
    }

    @Override
    public final int d(int i) {
        lu5 lu5Var = this.c;
        if (i == lu5Var.R1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= lu5Var.S1 && i < lu5Var.T1) {
            return 3;
        }
        if (i == lu5Var.V1) {
            return 4;
        }
        if (i == lu5Var.U1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                zd5 zd5Var = (zd5) view;
                TLObject E = E(i);
                Object object = zd5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                lu5 lu5Var = this.c;
                boolean z3 = false;
                if (i != lu5Var.T1) {
                    z = true;
                } else {
                    z = false;
                }
                zd5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    ej6 ej6Var = lu5Var.N1;
                    if (ej6Var != null && ej6Var.h(j2) >= 0) {
                        zd5Var.c(true, false);
                        zd5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (lu5Var.Z1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    zd5Var.c(z2, z3);
                    zd5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View sbVar;
        nk6 nk6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            lu5 lu5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        nk6 nk6Var2 = new nk6(context);
                        nk6Var2.b(2131232211, 7, sc6.M0(2131743034, null), true);
                        int i2 = pqb.n5;
                        nk6Var2.a(i2, i2);
                        nk6Var = nk6Var2;
                    } else {
                        md5 md5Var = new md5(context, null, 0, null, (byte) 1);
                        md5Var.setLayoutParams(new z99(-1, -1));
                        md5Var.e.setVisibility(8);
                        ou3 ou3Var = lu5Var.g2;
                        fsa fsaVar = md5Var.d;
                        if (ou3Var != null) {
                            fsaVar.setText(sc6.M0(2131750683, null));
                        } else {
                            fsaVar.setText(sc6.M0(2131747946, null));
                        }
                        md5Var.setAnimateLayoutChange(true);
                        nk6Var = md5Var;
                    }
                } else {
                    nk6Var = new View(context);
                }
                return new na9(nk6Var);
            }
            if (lu5Var.g2 != null) {
                z = true;
            } else {
                z = false;
            }
            sbVar = new zd5(context, 1, 0, z);
        } else {
            sbVar = new sb((byte) 17, context, this);
        }
        nk6Var = sbVar;
        return new na9(nk6Var);
    }
}
