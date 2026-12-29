package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sxe extends bh9 {
    public final txe c;

    public sxe(txe txeVar) {
        this.c = txeVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        txe txeVar = this.c;
        if (txeVar.r0) {
            return 0;
        }
        return txeVar.q0;
    }

    @Override
    public final int d(int i) {
        txe txeVar = this.c;
        if (i != txeVar.n0 && i != txeVar.k0) {
            if (i >= txeVar.l0 && i < txeVar.m0) {
                return 2;
            }
            if (i >= txeVar.o0 && i < txeVar.p0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = ci9Var.a;
        txe txeVar = this.c;
        xxe xxeVar = txeVar.z0;
        if (d(i) == 1) {
            kd5 kd5Var = (kd5) view;
            if (i == txeVar.k0) {
                kd5Var.setText(fj6.M0(2131743411, null));
            }
            if (i == txeVar.n0) {
                kd5Var.setText(fj6.M0(2131745285, null));
            }
        }
        if (d(i) == 2) {
            fwe fweVar = (fwe) view;
            fweVar.setTopic((TLRPC.TL_forumTopic) txeVar.i0.get(i - txeVar.l0));
            if (i != txeVar.m0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            fweVar.d = z2;
        }
        if (d(i) == 3) {
            dc7 dc7Var = (dc7) txeVar.j0.get(i - txeVar.o0);
            uxe uxeVar = (uxe) view;
            if (i != txeVar.p0 - 1) {
                z = true;
            } else {
                z = false;
            }
            uxeVar.e5 = z;
            i2 = ((e) xxeVar).currentAccount;
            long j2 = dc7.j2(i2, dc7Var.k, true, false);
            if (j2 == 0) {
                j2 = 1;
            }
            TLRPC.TL_forumTopic g = xxeVar.s.g(xxeVar.a, j2);
            if (g == null) {
                ug4.b("cant find topic " + j2);
                return;
            }
            uxeVar.f0(g, dc7.E0(dc7Var.k), dc7Var, false, false);
            uxeVar.setTopicIcon(g);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        xxe xxeVar = this.c.z0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? uxeVar = new uxe(xxeVar, viewGroup.getContext(), true);
                    z = ((e) xxeVar).inPreviewMode;
                    uxeVar.n0 = z;
                    frameLayout = uxeVar;
                } else {
                    gn4.h("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new fwe(viewGroup.getContext());
            }
        } else {
            frameLayout = new kd5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new oh9(-1, -2));
        return new ci9(frameLayout);
    }
}
