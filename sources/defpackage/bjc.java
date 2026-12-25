package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bjc extends tn9 {
    public final cjc c;

    public bjc(cjc cjcVar) {
        this.c = cjcVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        cjc cjcVar = this.c;
        if (cjcVar.r0) {
            return 0;
        }
        return cjcVar.q0;
    }

    @Override
    public final int d(int i) {
        cjc cjcVar = this.c;
        if (i != cjcVar.n0 && i != cjcVar.k0) {
            if (i >= cjcVar.l0 && i < cjcVar.m0) {
                return 2;
            }
            if (i >= cjcVar.o0 && i < cjcVar.p0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = vo9Var.a;
        cjc cjcVar = this.c;
        gjc gjcVar = cjcVar.z0;
        if (d(i) == 1) {
            rh5 rh5Var = (rh5) view;
            if (i == cjcVar.k0) {
                rh5Var.setText(uo6.M0(2131743445, null));
            }
            if (i == cjcVar.n0) {
                rh5Var.setText(uo6.M0(2131745318, null));
            }
        }
        if (d(i) == 2) {
            phc phcVar = (phc) view;
            phcVar.setTopic((TLRPC.TL_forumTopic) cjcVar.i0.get(i - cjcVar.l0));
            if (i != cjcVar.m0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            phcVar.d = z2;
        }
        if (d(i) == 3) {
            qh7 qh7Var = (qh7) cjcVar.j0.get(i - cjcVar.o0);
            djc djcVar = (djc) view;
            if (i != cjcVar.p0 - 1) {
                z = true;
            } else {
                z = false;
            }
            djcVar.d5 = z;
            i2 = ((e) gjcVar).currentAccount;
            long i22 = qh7.i2(i2, qh7Var.k, true, false);
            if (i22 == 0) {
                i22 = 1;
            }
            TLRPC.TL_forumTopic g = gjcVar.s.g(gjcVar.a, i22);
            if (g == null) {
                rk4.b("cant find topic " + i22);
                return;
            }
            djcVar.d0(g, qh7.E0(qh7Var.k), qh7Var, false, false);
            djcVar.setTopicIcon(g);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        gjc gjcVar = this.c.z0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? djcVar = new djc(gjcVar, viewGroup.getContext(), true);
                    z = ((e) gjcVar).inPreviewMode;
                    djcVar.n0 = z;
                    frameLayout = djcVar;
                } else {
                    hr4.g("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new phc(viewGroup.getContext());
            }
        } else {
            frameLayout = new rh5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new ho9(-1, -2));
        return new vo9(frameLayout);
    }
}
