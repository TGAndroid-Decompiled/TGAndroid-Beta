package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class uw5 extends qb9 {
    public final zw5 c;

    public uw5(zw5 zw5Var) {
        this.c = zw5Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        zw5 zw5Var = this.c;
        if (zw5Var.f2 != null) {
            qub qubVar = (qub) zw5Var.g2.get(i - zw5Var.R1);
            boolean D = nth.D(qubVar.id);
            int i2 = zw5Var.a;
            if (D) {
                return gg7.w1(i2).b2(Long.valueOf(qubVar.id));
            }
            return gg7.w1(i2).O0(Long.valueOf(-qubVar.id));
        }
        return (TLObject) zw5Var.X1.get(i - zw5Var.R1);
    }

    @Override
    public final int b() {
        return this.c.V1;
    }

    @Override
    public final int d(int i) {
        zw5 zw5Var = this.c;
        if (i == zw5Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= zw5Var.R1 && i < zw5Var.S1) {
            return 3;
        }
        if (i == zw5Var.U1) {
            return 4;
        }
        if (i == zw5Var.T1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                tg5 tg5Var = (tg5) view;
                TLObject E = E(i);
                Object object = tg5Var.getObject();
                if (object instanceof s8d) {
                    j = ((s8d) object).id;
                } else if (object instanceof iqb) {
                    j = -((iqb) object).id;
                } else {
                    j = 0;
                }
                zw5 zw5Var = this.c;
                boolean z3 = false;
                if (i != zw5Var.S1) {
                    z = true;
                } else {
                    z = false;
                }
                tg5Var.e(E, null, null, z);
                if (E instanceof s8d) {
                    j2 = ((s8d) E).id;
                } else if (E instanceof iqb) {
                    j2 = -((iqb) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    bm6 bm6Var = zw5Var.M1;
                    if (bm6Var != null && bm6Var.h(j2) >= 0) {
                        tg5Var.c(true, false);
                        tg5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (zw5Var.Y1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    tg5Var.c(z2, z3);
                    tg5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        kn6 kn6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            zw5 zw5Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        kn6 kn6Var2 = new kn6(context, null);
                        kn6Var2.b(2131232218, 7, rf6.M0(2131742798, null), true);
                        int i2 = ave.h5;
                        kn6Var2.a(i2, i2);
                        kn6Var = kn6Var2;
                    } else {
                        jg5 jg5Var = new jg5(context, null, 0, null, (byte) 1);
                        jg5Var.setLayoutParams(new dc9(-1, -1));
                        jg5Var.e.setVisibility(8);
                        et3 et3Var = zw5Var.f2;
                        ysa ysaVar = jg5Var.d;
                        if (et3Var != null) {
                            ysaVar.setText(rf6.M0(2131750649, null));
                        } else {
                            ysaVar.setText(rf6.M0(2131747759, null));
                        }
                        jg5Var.setAnimateLayoutChange(true);
                        kn6Var = jg5Var;
                    }
                } else {
                    kn6Var = new View(context);
                }
                return new rc9(kn6Var);
            }
            if (zw5Var.f2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new tg5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 19, context, this);
        }
        kn6Var = wbVar;
        return new rc9(kn6Var);
    }
}
