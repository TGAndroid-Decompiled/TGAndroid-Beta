package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class n9c extends zf9 {
    public final o9c c;

    public n9c(o9c o9cVar) {
        this.c = o9cVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        o9c o9cVar = this.c;
        if (o9cVar.o0) {
            return 0;
        }
        return o9cVar.n0;
    }

    @Override
    public final int d(int i) {
        o9c o9cVar = this.c;
        if (i != o9cVar.k0 && i != o9cVar.h0) {
            if (i >= o9cVar.i0 && i < o9cVar.j0) {
                return 2;
            }
            if (i >= o9cVar.l0 && i < o9cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = bh9Var.a;
        o9c o9cVar = this.c;
        s9c s9cVar = o9cVar.w0;
        if (d(i) == 1) {
            sb5 sb5Var = (sb5) view;
            if (i == o9cVar.h0) {
                sb5Var.setText(fi6.M0(2131743554, null));
            }
            if (i == o9cVar.k0) {
                sb5Var.setText(fi6.M0(2131745396, null));
            }
        }
        if (d(i) == 2) {
            b8c b8cVar = (b8c) view;
            b8cVar.setTopic((TLRPC.TL_forumTopic) o9cVar.f0.get(i - o9cVar.i0));
            if (i != o9cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            b8cVar.d = z2;
        }
        if (d(i) == 3) {
            xa7 xa7Var = (xa7) o9cVar.g0.get(i - o9cVar.l0);
            p9c p9cVar = (p9c) view;
            if (i != o9cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            p9cVar.a5 = z;
            i2 = ((e) s9cVar).currentAccount;
            long c2 = xa7.c2(i2, xa7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = s9cVar.s.f(s9cVar.a, c2);
            if (f == null) {
                zf4.b("cant find topic " + c2);
                return;
            }
            p9cVar.f0(f, xa7.B0(xa7Var.k), xa7Var, false, false);
            p9cVar.setTopicIcon(f);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        s9c s9cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? p9cVar = new p9c(s9cVar, viewGroup.getContext(), true);
                    z = ((e) s9cVar).inPreviewMode;
                    p9cVar.k0 = z;
                    frameLayout = p9cVar;
                } else {
                    im4.j("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new b8c(viewGroup.getContext());
            }
        } else {
            frameLayout = new sb5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new ng9(-1, -2));
        return new bh9(frameLayout);
    }
}
