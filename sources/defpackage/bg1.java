package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bg1 extends cg9 {
    public final ig1 c;

    public bg1(ig1 ig1Var) {
        this.c = ig1Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        ig1 ig1Var = this.c;
        dg9 dg9Var = ig1Var.b;
        ArrayList arrayList = ig1Var.w;
        if (dg9Var != null) {
            ArrayList arrayList2 = dg9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                dg9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                ig1Var.b.L2.add(Long.valueOf(bm.x2(3, arrayList.size() + 3)));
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
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3;
        boolean z;
        ig1 ig1Var = this.c;
        long j = ig1Var.y;
        int i4 = eh9Var.f;
        View view = eh9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) ig1Var.w.get(i - 4);
                    eg1 eg1Var = (eg1) view;
                    if (tL_username.editable) {
                        ig1Var.F = eg1Var;
                    } else if (ig1Var.F == eg1Var) {
                        ig1Var.F = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    eg1Var.a(tL_username, z, false, ig1Var.y);
                    return;
                }
                ig1Var.n = true;
                cg1 cg1Var = (cg1) view;
                ig1Var.E = cg1Var;
                cg1Var.a.setText(ig1Var.r);
                ig1Var.n = false;
                return;
            }
            mvb mvbVar = (mvb) view;
            if (j != 0) {
                i3 = 2131752912;
            } else {
                i3 = 2131743199;
            }
            mvbVar.setText(hi6.M0(i3, null));
            return;
        }
        vl5 vl5Var = (vl5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752960;
            } else {
                i2 = 2131745132;
            }
        } else {
            i2 = 2131743200;
        }
        vl5Var.setText(hi6.M0(i2, null));
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        ig1 ig1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new eh9(new ag1(this, ig1Var.getParentActivity(), ig1Var.getResourceProvider()));
                    }
                    return new eh9(new cg1(ig1Var, ig1Var.getParentActivity()));
                }
                return new eh9(new mvb(ig1Var.getParentActivity()));
            }
            hg1 hg1Var = new hg1(ig1Var, ig1Var.getParentActivity());
            hg1Var.setTag(-33024);
            return new eh9(hg1Var);
        }
        return new eh9(new vl5(ig1Var.getParentActivity()));
    }
}
