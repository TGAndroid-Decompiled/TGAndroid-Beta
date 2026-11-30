package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class k3c extends qa9 {
    public final m3c c;

    public k3c(m3c m3cVar) {
        this.c = m3cVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        m3c m3cVar = this.c;
        if (m3cVar.o0) {
            return 0;
        }
        return m3cVar.n0;
    }

    @Override
    public final int d(int i) {
        m3c m3cVar = this.c;
        if (i != m3cVar.k0 && i != m3cVar.h0) {
            if (i >= m3cVar.i0 && i < m3cVar.j0) {
                return 2;
            }
            if (i >= m3cVar.l0 && i < m3cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = ub9Var.a;
        m3c m3cVar = this.c;
        r3c r3cVar = m3cVar.w0;
        if (d(i) == 1) {
            p75 p75Var = (p75) view;
            if (i == m3cVar.h0) {
                p75Var.setText(xd6.M0(2131743643, null));
            }
            if (i == m3cVar.k0) {
                p75Var.setText(xd6.M0(2131745476, null));
            }
        }
        if (d(i) == 2) {
            x1c x1cVar = (x1c) view;
            x1cVar.setTopic((TLRPC.TL_forumTopic) m3cVar.f0.get(i - m3cVar.i0));
            if (i != m3cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            x1cVar.d = z2;
        }
        if (d(i) == 3) {
            a77 a77Var = (a77) m3cVar.g0.get(i - m3cVar.l0);
            n3c n3cVar = (n3c) view;
            if (i != m3cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            n3cVar.b5 = z;
            i2 = ((e) r3cVar).currentAccount;
            long b2 = a77.b2(i2, a77Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = r3cVar.s.f(r3cVar.a, b2);
            if (f == null) {
                ed4.b("cant find topic " + b2);
                return;
            }
            n3cVar.h0(f, a77.B0(a77Var.k), a77Var, false, false);
            n3cVar.setTopicIcon(f);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        r3c r3cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? n3cVar = new n3c(r3cVar, viewGroup.getContext(), true);
                    z = ((e) r3cVar).inPreviewMode;
                    n3cVar.l0 = z;
                    frameLayout = n3cVar;
                } else {
                    oj4.i("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new x1c(viewGroup.getContext());
            }
        } else {
            frameLayout = new p75(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new gb9(-1, -2));
        return new ub9(frameLayout);
    }
}
