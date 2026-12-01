package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n4c extends pb9 {
    public final p4c c;

    public n4c(p4c p4cVar) {
        this.c = p4cVar;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        p4c p4cVar = this.c;
        if (p4cVar.o0) {
            return 0;
        }
        return p4cVar.n0;
    }

    @Override
    public final int d(int i) {
        p4c p4cVar = this.c;
        if (i != p4cVar.k0 && i != p4cVar.h0) {
            if (i >= p4cVar.i0 && i < p4cVar.j0) {
                return 2;
            }
            if (i >= p4cVar.l0 && i < p4cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = vc9Var.a;
        p4c p4cVar = this.c;
        t4c t4cVar = p4cVar.w0;
        if (d(i) == 1) {
            m85 m85Var = (m85) view;
            if (i == p4cVar.h0) {
                m85Var.setText(ue6.M0(2131743643, null));
            }
            if (i == p4cVar.k0) {
                m85Var.setText(ue6.M0(2131745476, null));
            }
        }
        if (d(i) == 2) {
            b3c b3cVar = (b3c) view;
            b3cVar.setTopic((TLRPC.TL_forumTopic) p4cVar.f0.get(i - p4cVar.i0));
            if (i != p4cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            b3cVar.d = z2;
        }
        if (d(i) == 3) {
            z77 z77Var = (z77) p4cVar.g0.get(i - p4cVar.l0);
            q4c q4cVar = (q4c) view;
            if (i != p4cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            q4cVar.b5 = z;
            i2 = ((e) t4cVar).currentAccount;
            long b2 = z77.b2(i2, z77Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = t4cVar.s.f(t4cVar.a, b2);
            if (f == null) {
                zd4.b("cant find topic " + b2);
                return;
            }
            q4cVar.g0(f, z77.B0(z77Var.k), z77Var, false, false);
            q4cVar.setTopicIcon(f);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        t4c t4cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? q4cVar = new q4c(t4cVar, viewGroup.getContext(), true);
                    z = ((e) t4cVar).inPreviewMode;
                    q4cVar.l0 = z;
                    frameLayout = q4cVar;
                } else {
                    kk4.j("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new b3c(viewGroup.getContext());
            }
        } else {
            frameLayout = new m85(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new hc9(-1, -2));
        return new vc9(frameLayout);
    }
}
