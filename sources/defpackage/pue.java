package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pue extends jf9 {
    public final que c;

    public pue(que queVar) {
        this.c = queVar;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        que queVar = this.c;
        if (queVar.r0) {
            return 0;
        }
        return queVar.q0;
    }

    @Override
    public final int d(int i) {
        que queVar = this.c;
        if (i != queVar.n0 && i != queVar.k0) {
            if (i >= queVar.l0 && i < queVar.m0) {
                return 2;
            }
            if (i >= queVar.o0 && i < queVar.p0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = kg9Var.a;
        que queVar = this.c;
        uue uueVar = queVar.z0;
        if (d(i) == 1) {
            id5 id5Var = (id5) view;
            if (i == queVar.k0) {
                id5Var.setText(ki6.M0(2131743445, null));
            }
            if (i == queVar.n0) {
                id5Var.setText(ki6.M0(2131745318, null));
            }
        }
        if (d(i) == 2) {
            cte cteVar = (cte) view;
            cteVar.setTopic((TLRPC.TL_forumTopic) queVar.i0.get(i - queVar.l0));
            if (i != queVar.m0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            cteVar.d = z2;
        }
        if (d(i) == 3) {
            xa7 xa7Var = (xa7) queVar.j0.get(i - queVar.o0);
            rue rueVar = (rue) view;
            if (i != queVar.p0 - 1) {
                z = true;
            } else {
                z = false;
            }
            rueVar.e5 = z;
            i2 = ((e) uueVar).currentAccount;
            long j2 = xa7.j2(i2, xa7Var.k, true, false);
            if (j2 == 0) {
                j2 = 1;
            }
            TLRPC.TL_forumTopic g = uueVar.s.g(uueVar.a, j2);
            if (g == null) {
                tg4.b("cant find topic " + j2);
                return;
            }
            rueVar.f0(g, xa7.E0(xa7Var.k), xa7Var, false, false);
            rueVar.setTopicIcon(g);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        uue uueVar = this.c.z0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? rueVar = new rue(uueVar, viewGroup.getContext(), true);
                    z = ((e) uueVar).inPreviewMode;
                    rueVar.n0 = z;
                    frameLayout = rueVar;
                } else {
                    fn4.g("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new cte(viewGroup.getContext());
            }
        } else {
            frameLayout = new id5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new wf9(-1, -2));
        return new kg9(frameLayout);
    }
}
