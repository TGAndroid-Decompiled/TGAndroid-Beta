package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e66 extends to9 {
    public final k66 c;

    public e66(k66 k66Var) {
        this.c = k66Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        k66 k66Var = this.c;
        if (k66Var.f2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) k66Var.g2.get(i - k66Var.R1);
            boolean D = km3.D(dialog.id);
            int i2 = k66Var.a;
            if (D) {
                return pq7.v1(i2).a2(Long.valueOf(dialog.id));
            }
            return pq7.v1(i2).N0(Long.valueOf(-dialog.id));
        }
        return (TLObject) k66Var.X1.get(i - k66Var.R1);
    }

    @Override
    public final int b() {
        return this.c.V1;
    }

    @Override
    public final int d(int i) {
        k66 k66Var = this.c;
        if (i == k66Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= k66Var.R1 && i < k66Var.S1) {
            return 3;
        }
        if (i == k66Var.U1) {
            return 4;
        }
        if (i == k66Var.T1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                mp5 mp5Var = (mp5) view;
                TLObject E = E(i);
                Object object = mp5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                k66 k66Var = this.c;
                boolean z3 = false;
                if (i != k66Var.S1) {
                    z = true;
                } else {
                    z = false;
                }
                mp5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    mv6 mv6Var = k66Var.M1;
                    if (mv6Var != null && mv6Var.h(j2) >= 0) {
                        mp5Var.c(true, false);
                        mp5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (k66Var.Y1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    mp5Var.c(z2, z3);
                    mp5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        vw6 vw6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            k66 k66Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        vw6 vw6Var2 = new vw6(context, null);
                        vw6Var2.b(2131232218, 7, xo6.M0(2131742832, null), true);
                        int i2 = l8c.h5;
                        vw6Var2.a(i2, i2);
                        vw6Var = vw6Var2;
                    } else {
                        bp5 bp5Var = new bp5(context, null, 0, null, (byte) 1);
                        bp5Var.setLayoutParams(new hp9(-1, -1));
                        bp5Var.e.setVisibility(8);
                        ay3 ay3Var = k66Var.f2;
                        e9b e9bVar = bp5Var.d;
                        if (ay3Var != null) {
                            e9bVar.setText(xo6.M0(2131750649, null));
                        } else {
                            e9bVar.setText(xo6.M0(2131747789, null));
                        }
                        bp5Var.setAnimateLayoutChange(true);
                        vw6Var = bp5Var;
                    }
                } else {
                    vw6Var = new View(context);
                }
                return new vp9(vw6Var);
            }
            if (k66Var.f2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new mp5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 17, context, this);
        }
        vw6Var = wbVar;
        return new vp9(vw6Var);
    }
}
