package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a8c extends gf9 {
    public final b8c c;

    public a8c(b8c b8cVar) {
        this.c = b8cVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        b8c b8cVar = this.c;
        if (b8cVar.o0) {
            return 0;
        }
        return b8cVar.n0;
    }

    @Override
    public final int d(int i) {
        b8c b8cVar = this.c;
        if (i != b8cVar.k0 && i != b8cVar.h0) {
            if (i >= b8cVar.i0 && i < b8cVar.j0) {
                return 2;
            }
            if (i >= b8cVar.l0 && i < b8cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = ig9Var.a;
        b8c b8cVar = this.c;
        f8c f8cVar = b8cVar.w0;
        if (d(i) == 1) {
            bb5 bb5Var = (bb5) view;
            if (i == b8cVar.h0) {
                bb5Var.setText(kh6.M0(2131743584, null));
            }
            if (i == b8cVar.k0) {
                bb5Var.setText(kh6.M0(2131745420, null));
            }
        }
        if (d(i) == 2) {
            o6c o6cVar = (o6c) view;
            o6cVar.setTopic((TLRPC.TL_forumTopic) b8cVar.f0.get(i - b8cVar.i0));
            if (i != b8cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            o6cVar.d = z2;
        }
        if (d(i) == 3) {
            pa7 pa7Var = (pa7) b8cVar.g0.get(i - b8cVar.l0);
            c8c c8cVar = (c8c) view;
            if (i != b8cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            c8cVar.a5 = z;
            i2 = ((e) f8cVar).currentAccount;
            long c2 = pa7.c2(i2, pa7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = f8cVar.s.f(f8cVar.a, c2);
            if (f == null) {
                mf4.b("cant find topic " + c2);
                return;
            }
            c8cVar.f0(f, pa7.B0(pa7Var.k), pa7Var, false, false);
            c8cVar.setTopicIcon(f);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        f8c f8cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? c8cVar = new c8c(f8cVar, viewGroup.getContext(), true);
                    z = ((e) f8cVar).inPreviewMode;
                    c8cVar.k0 = z;
                    frameLayout = c8cVar;
                } else {
                    ul4.j("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new o6c(viewGroup.getContext());
            }
        } else {
            frameLayout = new bb5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new uf9(-1, -2));
        return new ig9(frameLayout);
    }
}
