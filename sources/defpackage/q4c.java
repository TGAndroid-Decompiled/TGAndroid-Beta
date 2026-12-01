package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q4c extends sb9 {
    public final s4c c;

    public q4c(s4c s4cVar) {
        this.c = s4cVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        s4c s4cVar = this.c;
        if (s4cVar.o0) {
            return 0;
        }
        return s4cVar.n0;
    }

    @Override
    public final int d(int i) {
        s4c s4cVar = this.c;
        if (i != s4cVar.k0 && i != s4cVar.h0) {
            if (i >= s4cVar.i0 && i < s4cVar.j0) {
                return 2;
            }
            if (i >= s4cVar.l0 && i < s4cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = yc9Var.a;
        s4c s4cVar = this.c;
        w4c w4cVar = s4cVar.w0;
        if (d(i) == 1) {
            n85 n85Var = (n85) view;
            if (i == s4cVar.h0) {
                n85Var.setText(ve6.M0(2131743643, null));
            }
            if (i == s4cVar.k0) {
                n85Var.setText(ve6.M0(2131745476, null));
            }
        }
        if (d(i) == 2) {
            e3c e3cVar = (e3c) view;
            e3cVar.setTopic((TLRPC.TL_forumTopic) s4cVar.f0.get(i - s4cVar.i0));
            if (i != s4cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            e3cVar.d = z2;
        }
        if (d(i) == 3) {
            a87 a87Var = (a87) s4cVar.g0.get(i - s4cVar.l0);
            t4c t4cVar = (t4c) view;
            if (i != s4cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            t4cVar.b5 = z;
            i2 = ((e) w4cVar).currentAccount;
            long b2 = a87.b2(i2, a87Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = w4cVar.s.f(w4cVar.a, b2);
            if (f == null) {
                ae4.b("cant find topic " + b2);
                return;
            }
            t4cVar.g0(f, a87.B0(a87Var.k), a87Var, false, false);
            t4cVar.setTopicIcon(f);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        w4c w4cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? t4cVar = new t4c(w4cVar, viewGroup.getContext(), true);
                    z = ((e) w4cVar).inPreviewMode;
                    t4cVar.l0 = z;
                    frameLayout = t4cVar;
                } else {
                    kk4.j("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new e3c(viewGroup.getContext());
            }
        } else {
            frameLayout = new n85(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new kc9(-1, -2));
        return new yc9(frameLayout);
    }
}
