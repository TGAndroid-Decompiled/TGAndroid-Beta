package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qe1 extends qa9 {
    public final xe1 c;

    public qe1(xe1 xe1Var) {
        this.c = xe1Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        xe1 xe1Var = this.c;
        ra9 ra9Var = xe1Var.b;
        ArrayList arrayList = xe1Var.w;
        if (ra9Var != null) {
            ArrayList arrayList2 = ra9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                ra9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                xe1Var.b.L2.add(Long.valueOf(hl.v2(3, arrayList.size() + 3)));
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
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3;
        boolean z;
        xe1 xe1Var = this.c;
        long j = xe1Var.y;
        int i4 = ub9Var.f;
        View view = ub9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) xe1Var.w.get(i - 4);
                    te1 te1Var = (te1) view;
                    if (tL_username.editable) {
                        xe1Var.F = te1Var;
                    } else if (xe1Var.F == te1Var) {
                        xe1Var.F = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    te1Var.a(tL_username, z, false, xe1Var.y);
                    return;
                }
                xe1Var.n = true;
                re1 re1Var = (re1) view;
                xe1Var.E = re1Var;
                re1Var.a.setText(xe1Var.r);
                xe1Var.n = false;
                return;
            }
            fpb fpbVar = (fpb) view;
            if (j != 0) {
                i3 = 2131752910;
            } else {
                i3 = 2131743288;
            }
            fpbVar.setText(xd6.M0(i3, null));
            return;
        }
        oh5 oh5Var = (oh5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752958;
            } else {
                i2 = 2131745218;
            }
        } else {
            i2 = 2131743289;
        }
        oh5Var.setText(xd6.M0(i2, null));
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        xe1 xe1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new ub9(new pe1(this, xe1Var.getParentActivity(), xe1Var.getResourceProvider()));
                    }
                    return new ub9(new re1(xe1Var, xe1Var.getParentActivity()));
                }
                return new ub9(new fpb(xe1Var.getParentActivity()));
            }
            we1 we1Var = new we1(xe1Var, xe1Var.getParentActivity());
            we1Var.setTag(-33024);
            return new ub9(we1Var);
        }
        return new ub9(new oh5(xe1Var.getParentActivity()));
    }
}
