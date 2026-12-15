package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u9c extends cg9 {
    public final v9c c;

    public u9c(v9c v9cVar) {
        this.c = v9cVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        v9c v9cVar = this.c;
        if (v9cVar.o0) {
            return 0;
        }
        return v9cVar.n0;
    }

    @Override
    public final int d(int i) {
        v9c v9cVar = this.c;
        if (i != v9cVar.k0 && i != v9cVar.h0) {
            if (i >= v9cVar.i0 && i < v9cVar.j0) {
                return 2;
            }
            if (i >= v9cVar.l0 && i < v9cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = eh9Var.a;
        v9c v9cVar = this.c;
        z9c z9cVar = v9cVar.w0;
        if (d(i) == 1) {
            ub5 ub5Var = (ub5) view;
            if (i == v9cVar.h0) {
                ub5Var.setText(hi6.M0(2131743554, null));
            }
            if (i == v9cVar.k0) {
                ub5Var.setText(hi6.M0(2131745396, null));
            }
        }
        if (d(i) == 2) {
            i8c i8cVar = (i8c) view;
            i8cVar.setTopic((TLRPC.TL_forumTopic) v9cVar.f0.get(i - v9cVar.i0));
            if (i != v9cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            i8cVar.d = z2;
        }
        if (d(i) == 3) {
            ab7 ab7Var = (ab7) v9cVar.g0.get(i - v9cVar.l0);
            w9c w9cVar = (w9c) view;
            if (i != v9cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            w9cVar.a5 = z;
            i2 = ((e) z9cVar).currentAccount;
            long c2 = ab7.c2(i2, ab7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = z9cVar.s.f(z9cVar.a, c2);
            if (f == null) {
                bg4.b("cant find topic " + c2);
                return;
            }
            w9cVar.f0(f, ab7.B0(ab7Var.k), ab7Var, false, false);
            w9cVar.setTopicIcon(f);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        z9c z9cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? w9cVar = new w9c(z9cVar, viewGroup.getContext(), true);
                    z = ((e) z9cVar).inPreviewMode;
                    w9cVar.k0 = z;
                    frameLayout = w9cVar;
                } else {
                    km4.j("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new i8c(viewGroup.getContext());
            }
        } else {
            frameLayout = new ub5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new qg9(-1, -2));
        return new eh9(frameLayout);
    }
}
