package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u7c extends xe9 {
    public final v7c c;

    public u7c(v7c v7cVar) {
        this.c = v7cVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        v7c v7cVar = this.c;
        if (v7cVar.o0) {
            return 0;
        }
        return v7cVar.n0;
    }

    @Override
    public final int d(int i) {
        v7c v7cVar = this.c;
        if (i != v7cVar.k0 && i != v7cVar.h0) {
            if (i >= v7cVar.i0 && i < v7cVar.j0) {
                return 2;
            }
            if (i >= v7cVar.l0 && i < v7cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = zf9Var.a;
        v7c v7cVar = this.c;
        z7c z7cVar = v7cVar.w0;
        if (d(i) == 1) {
            ab5 ab5Var = (ab5) view;
            if (i == v7cVar.h0) {
                ab5Var.setText(jh6.M0(2131743570, null));
            }
            if (i == v7cVar.k0) {
                ab5Var.setText(jh6.M0(2131745412, null));
            }
        }
        if (d(i) == 2) {
            i6c i6cVar = (i6c) view;
            i6cVar.setTopic((TLRPC.TL_forumTopic) v7cVar.f0.get(i - v7cVar.i0));
            if (i != v7cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            i6cVar.d = z2;
        }
        if (d(i) == 3) {
            ca7 ca7Var = (ca7) v7cVar.g0.get(i - v7cVar.l0);
            w7c w7cVar = (w7c) view;
            if (i != v7cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            w7cVar.a5 = z;
            i2 = ((e) z7cVar).currentAccount;
            long c2 = ca7.c2(i2, ca7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = z7cVar.s.f(z7cVar.a, c2);
            if (f == null) {
                lf4.b("cant find topic " + c2);
                return;
            }
            w7cVar.f0(f, ca7.B0(ca7Var.k), ca7Var, false, false);
            w7cVar.setTopicIcon(f);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        z7c z7cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? w7cVar = new w7c(z7cVar, viewGroup.getContext(), true);
                    z = ((e) z7cVar).inPreviewMode;
                    w7cVar.k0 = z;
                    frameLayout = w7cVar;
                } else {
                    ul4.i("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new i6c(viewGroup.getContext());
            }
        } else {
            frameLayout = new ab5(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new lf9(-1, -2));
        return new zf9(frameLayout);
    }
}
