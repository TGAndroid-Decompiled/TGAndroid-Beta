package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o2c extends t99 {
    public final q2c c;

    public o2c(q2c q2cVar) {
        this.c = q2cVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        q2c q2cVar = this.c;
        if (q2cVar.o0) {
            return 0;
        }
        return q2cVar.n0;
    }

    @Override
    public final int d(int i) {
        q2c q2cVar = this.c;
        if (i != q2cVar.k0 && i != q2cVar.h0) {
            if (i >= q2cVar.i0 && i < q2cVar.j0) {
                return 2;
            }
            if (i >= q2cVar.l0 && i < q2cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = xa9Var.a;
        q2c q2cVar = this.c;
        u2c u2cVar = q2cVar.w0;
        if (d(i) == 1) {
            h75 h75Var = (h75) view;
            if (i == q2cVar.h0) {
                h75Var.setText(nd6.M0(2131743619, null));
            }
            if (i == q2cVar.k0) {
                h75Var.setText(nd6.M0(2131745452, null));
            }
        }
        if (d(i) == 2) {
            b1c b1cVar = (b1c) view;
            b1cVar.setTopic((TLRPC.TL_forumTopic) q2cVar.f0.get(i - q2cVar.i0));
            if (i != q2cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            b1cVar.d = z2;
        }
        if (d(i) == 3) {
            s67 s67Var = (s67) q2cVar.g0.get(i - q2cVar.l0);
            r2c r2cVar = (r2c) view;
            if (i != q2cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            r2cVar.b5 = z;
            i2 = ((e) u2cVar).currentAccount;
            long b2 = s67.b2(i2, s67Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = u2cVar.s.f(u2cVar.a, b2);
            if (f == null) {
                fd4.b("cant find topic " + b2);
                return;
            }
            r2cVar.h0(f, s67.B0(s67Var.k), s67Var, false, false);
            r2cVar.setTopicIcon(f);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        u2c u2cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? r2cVar = new r2c(u2cVar, viewGroup.getContext(), true);
                    z = ((e) u2cVar).inPreviewMode;
                    r2cVar.l0 = z;
                    frameLayout = r2cVar;
                } else {
                    qj4.k("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new b1c(viewGroup.getContext());
            }
        } else {
            frameLayout = new h75(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new ja9(-1, -2));
        return new xa9(frameLayout);
    }
}
