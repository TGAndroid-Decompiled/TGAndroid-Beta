package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vf1 extends be9 {
    public final cg1 c;

    public vf1(cg1 cg1Var) {
        this.c = cg1Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        cg1 cg1Var = this.c;
        ce9 ce9Var = cg1Var.b;
        ArrayList arrayList = cg1Var.w;
        if (ce9Var != null) {
            ArrayList arrayList2 = ce9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                ce9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                cg1Var.b.L2.add(Long.valueOf(ul.w2(3, arrayList.size() + 3)));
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
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3;
        boolean z;
        cg1 cg1Var = this.c;
        long j = cg1Var.y;
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) cg1Var.w.get(i - 4);
                    yf1 yf1Var = (yf1) view;
                    if (tL_username.editable) {
                        cg1Var.F = yf1Var;
                    } else if (cg1Var.F == yf1Var) {
                        cg1Var.F = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yf1Var.a(tL_username, z, false, cg1Var.y);
                    return;
                }
                cg1Var.n = true;
                wf1 wf1Var = (wf1) view;
                cg1Var.E = wf1Var;
                wf1Var.a.setText(cg1Var.r);
                cg1Var.n = false;
                return;
            }
            atb atbVar = (atb) view;
            if (j != 0) {
                i3 = 2131752911;
            } else {
                i3 = 2131743238;
            }
            atbVar.setText(fg6.M0(i3, null));
            return;
        }
        vj5 vj5Var = (vj5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752959;
            } else {
                i2 = 2131745171;
            }
        } else {
            i2 = 2131743239;
        }
        vj5Var.setText(fg6.M0(i2, null));
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        cg1 cg1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new ef9(new uf1(this, cg1Var.getParentActivity(), cg1Var.getResourceProvider()));
                    }
                    return new ef9(new wf1(cg1Var, cg1Var.getParentActivity()));
                }
                return new ef9(new atb(cg1Var.getParentActivity()));
            }
            bg1 bg1Var = new bg1(cg1Var, cg1Var.getParentActivity());
            bg1Var.setTag(-33024);
            return new ef9(bg1Var);
        }
        return new ef9(new vj5(cg1Var.getParentActivity()));
    }
}
