package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qe1 extends k99 {
    public final xe1 c;

    public qe1(xe1 xe1Var) {
        this.c = xe1Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        xe1 xe1Var = this.c;
        l99 l99Var = xe1Var.b;
        ArrayList arrayList = xe1Var.w;
        if (l99Var != null) {
            ArrayList arrayList2 = l99Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                l99Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                xe1Var.b.L2.add(Long.valueOf(gl.v2(3, arrayList.size() + 3)));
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
    public final void t(na9 na9Var, int i) {
        int i2;
        int i3;
        boolean z;
        xe1 xe1Var = this.c;
        long j = xe1Var.y;
        int i4 = na9Var.f;
        View view = na9Var.a;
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
            xnb xnbVar = (xnb) view;
            if (j != 0) {
                i3 = 2131752910;
            } else {
                i3 = 2131743288;
            }
            xnbVar.setText(sc6.M0(i3, null));
            return;
        }
        kg5 kg5Var = (kg5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752958;
            } else {
                i2 = 2131745218;
            }
        } else {
            i2 = 2131743289;
        }
        kg5Var.setText(sc6.M0(i2, null));
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        xe1 xe1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new na9(new pe1(this, xe1Var.getParentActivity(), xe1Var.getResourceProvider()));
                    }
                    return new na9(new re1(xe1Var, xe1Var.getParentActivity()));
                }
                return new na9(new xnb(xe1Var.getParentActivity()));
            }
            we1 we1Var = new we1(xe1Var, xe1Var.getParentActivity());
            we1Var.setTag(-33024);
            return new na9(we1Var);
        }
        return new na9(new kg5(xe1Var.getParentActivity()));
    }
}
