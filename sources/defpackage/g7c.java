package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g7c extends be9 {
    public final h7c c;

    public g7c(h7c h7cVar) {
        this.c = h7cVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        h7c h7cVar = this.c;
        if (h7cVar.o0) {
            return 0;
        }
        return h7cVar.n0;
    }

    @Override
    public final int d(int i) {
        h7c h7cVar = this.c;
        if (i != h7cVar.k0 && i != h7cVar.h0) {
            if (i >= h7cVar.i0 && i < h7cVar.j0) {
                return 2;
            }
            if (i >= h7cVar.l0 && i < h7cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = ef9Var.a;
        h7c h7cVar = this.c;
        l7c l7cVar = h7cVar.w0;
        if (d(i) == 1) {
            w95 w95Var = (w95) view;
            if (i == h7cVar.h0) {
                w95Var.setText(fg6.M0(2131743593, null));
            }
            if (i == h7cVar.k0) {
                w95Var.setText(fg6.M0(2131745429, null));
            }
        }
        if (d(i) == 2) {
            u5c u5cVar = (u5c) view;
            u5cVar.setTopic((TLRPC.TL_forumTopic) h7cVar.f0.get(i - h7cVar.i0));
            if (i != h7cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            u5cVar.d = z2;
        }
        if (d(i) == 3) {
            k97 k97Var = (k97) h7cVar.g0.get(i - h7cVar.l0);
            i7c i7cVar = (i7c) view;
            if (i != h7cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            i7cVar.a5 = z;
            i2 = ((e) l7cVar).currentAccount;
            long c2 = k97.c2(i2, k97Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = l7cVar.s.f(l7cVar.a, c2);
            if (f == null) {
                if4.b("cant find topic " + c2);
                return;
            }
            i7cVar.g0(f, k97.B0(k97Var.k), k97Var, false, false);
            i7cVar.setTopicIcon(f);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        l7c l7cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? i7cVar = new i7c(l7cVar, viewGroup.getContext(), true);
                    z = ((e) l7cVar).inPreviewMode;
                    i7cVar.k0 = z;
                    frameLayout = i7cVar;
                } else {
                    ql4.i("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new u5c(viewGroup.getContext());
            }
        } else {
            frameLayout = new w95(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new qe9(-1, -2));
        return new ef9(frameLayout);
    }
}
