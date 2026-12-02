package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pf1 extends lc9 {
    public final wf1 c;

    public pf1(wf1 wf1Var) {
        this.c = wf1Var;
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
        wf1 wf1Var = this.c;
        mc9 mc9Var = wf1Var.b;
        ArrayList arrayList = wf1Var.w;
        if (mc9Var != null) {
            ArrayList arrayList2 = mc9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                mc9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                wf1Var.b.L2.add(Long.valueOf(ol.v2(3, arrayList.size() + 3)));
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
        wf1 wf1Var = this.c;
        long j = wf1Var.y;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) wf1Var.w.get(i - 4);
                    sf1 sf1Var = (sf1) view;
                    if (tL_username.editable) {
                        wf1Var.F = sf1Var;
                    } else if (wf1Var.F == sf1Var) {
                        wf1Var.F = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sf1Var.a(tL_username, z, false, wf1Var.y);
                    return;
                }
                wf1Var.n = true;
                qf1 qf1Var = (qf1) view;
                wf1Var.E = qf1Var;
                qf1Var.a.setText(wf1Var.r);
                wf1Var.n = false;
                return;
            }
            grb grbVar = (grb) view;
            if (j != 0) {
                i3 = 2131752910;
            } else {
                i3 = 2131743282;
            }
            grbVar.setText(pf6.M0(i3, null));
            return;
        }
        gj5 gj5Var = (gj5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752958;
            } else {
                i2 = 2131745213;
            }
        } else {
            i2 = 2131743283;
        }
        gj5Var.setText(pf6.M0(i2, null));
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        wf1 wf1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new pd9(new of1(this, wf1Var.getParentActivity(), wf1Var.getResourceProvider()));
                    }
                    return new pd9(new qf1(wf1Var, wf1Var.getParentActivity()));
                }
                return new pd9(new grb(wf1Var.getParentActivity()));
            }
            vf1 vf1Var = new vf1(wf1Var, wf1Var.getParentActivity());
            vf1Var.setTag(-33024);
            return new pd9(vf1Var);
        }
        return new pd9(new gj5(wf1Var.getParentActivity()));
    }
}
