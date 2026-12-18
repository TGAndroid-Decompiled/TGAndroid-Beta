package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gic extends an9 {
    public final hic c;

    public gic(hic hicVar) {
        this.c = hicVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        hic hicVar = this.c;
        if (hicVar.r0) {
            return 0;
        }
        return hicVar.q0;
    }

    @Override
    public final int d(int i) {
        hic hicVar = this.c;
        if (i != hicVar.n0 && i != hicVar.k0) {
            if (i >= hicVar.l0 && i < hicVar.m0) {
                return 2;
            }
            if (i >= hicVar.o0 && i < hicVar.p0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = co9Var.a;
        hic hicVar = this.c;
        lic licVar = hicVar.z0;
        if (d(i) == 1) {
            og5 og5Var = (og5) view;
            if (i == hicVar.k0) {
                og5Var.setText(on6.M0(2131743518, null));
            }
            if (i == hicVar.n0) {
                og5Var.setText(on6.M0(2131745360, null));
            }
        }
        if (d(i) == 2) {
            tgc tgcVar = (tgc) view;
            tgcVar.setTopic((TLRPC.TL_forumTopic) hicVar.i0.get(i - hicVar.l0));
            if (i != hicVar.m0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            tgcVar.d = z2;
        }
        if (d(i) == 3) {
            ug7 ug7Var = (ug7) hicVar.j0.get(i - hicVar.o0);
            iic iicVar = (iic) view;
            if (i != hicVar.p0 - 1) {
                z = true;
            } else {
                z = false;
            }
            iicVar.d5 = z;
            i2 = ((e) licVar).currentAccount;
            long e2 = ug7.e2(i2, ug7Var.k, true, false);
            if (e2 == 0) {
                e2 = 1;
            }
            TLRPC.TL_forumTopic f = licVar.s.f(licVar.a, e2);
            if (f == null) {
                pj4.b("cant find topic " + e2);
                return;
            }
            iicVar.e0(f, ug7.B0(ug7Var.k), ug7Var, false, false);
            iicVar.setTopicIcon(f);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        lic licVar = this.c.z0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? iicVar = new iic(licVar, viewGroup.getContext(), true);
                    z = ((e) licVar).inPreviewMode;
                    iicVar.n0 = z;
                    frameLayout = iicVar;
                } else {
                    cq4.i("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new tgc(viewGroup.getContext());
            }
        } else {
            frameLayout = new og5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new on9(-1, -2));
        return new co9(frameLayout);
    }
}
