package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qf1 extends lc9 {
    public final xf1 c;

    public qf1(xf1 xf1Var) {
        this.c = xf1Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        xf1 xf1Var = this.c;
        mc9 mc9Var = xf1Var.b;
        ArrayList arrayList = xf1Var.w;
        if (mc9Var != null) {
            ArrayList arrayList2 = mc9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                mc9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                xf1Var.b.L2.add(Long.valueOf(pl.w2(3, arrayList.size() + 3)));
            }
        }
        if (arrayList.size() > 0) {
            i = arrayList.size() + 2;
        } else {
            i = 0;
        }
        return i + 3;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 0;
        }
        if (i == b() - 1) {
            return 2;
        }
        return 4;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3;
        boolean z;
        xf1 xf1Var = this.c;
        long j = xf1Var.y;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) xf1Var.w.get(i - 4);
                    tf1 tf1Var = (tf1) view;
                    if (tL_username.editable) {
                        xf1Var.F = tf1Var;
                    } else if (xf1Var.F == tf1Var) {
                        xf1Var.F = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tf1Var.a(tL_username, z, false, xf1Var.y);
                    return;
                }
                xf1Var.n = true;
                rf1 rf1Var = (rf1) view;
                xf1Var.E = rf1Var;
                rf1Var.a.setText(xf1Var.r);
                xf1Var.n = false;
                return;
            }
            grb grbVar = (grb) view;
            if (j != 0) {
                i3 = 2131752910;
            } else {
                i3 = 2131743280;
            }
            grbVar.setText(qf6.M0(i3, null));
            return;
        }
        hj5 hj5Var = (hj5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752958;
            } else {
                i2 = 2131745211;
            }
        } else {
            i2 = 2131743281;
        }
        hj5Var.setText(qf6.M0(i2, null));
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        xf1 xf1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new pd9(new pf1(this, xf1Var.getParentActivity(), xf1Var.getResourceProvider()));
                    }
                    return new pd9(new rf1(xf1Var, xf1Var.getParentActivity()));
                }
                return new pd9(new grb(xf1Var.getParentActivity()));
            }
            wf1 wf1Var = new wf1(xf1Var, xf1Var.getParentActivity());
            wf1Var.setTag(-33024);
            return new pd9(wf1Var);
        }
        return new pd9(new hj5(xf1Var.getParentActivity()));
    }
}
