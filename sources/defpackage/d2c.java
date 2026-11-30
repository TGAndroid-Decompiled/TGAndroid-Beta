package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class d2c extends k99 {
    public final f2c c;

    public d2c(f2c f2cVar) {
        this.c = f2cVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        f2c f2cVar = this.c;
        if (f2cVar.o0) {
            return 0;
        }
        return f2cVar.n0;
    }

    @Override
    public final int d(int i) {
        f2c f2cVar = this.c;
        if (i != f2cVar.k0 && i != f2cVar.h0) {
            if (i >= f2cVar.i0 && i < f2cVar.j0) {
                return 2;
            }
            if (i >= f2cVar.l0 && i < f2cVar.m0) {
                return 3;
            }
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        int i2;
        boolean z2;
        View view = na9Var.a;
        f2c f2cVar = this.c;
        k2c k2cVar = f2cVar.w0;
        if (d(i) == 1) {
            m65 m65Var = (m65) view;
            if (i == f2cVar.h0) {
                m65Var.setText(sc6.M0(2131743643, null));
            }
            if (i == f2cVar.k0) {
                m65Var.setText(sc6.M0(2131745476, null));
            }
        }
        if (d(i) == 2) {
            q0c q0cVar = (q0c) view;
            q0cVar.setTopic((TLRPC.TL_forumTopic) f2cVar.f0.get(i - f2cVar.i0));
            if (i != f2cVar.j0 - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            q0cVar.d = z2;
        }
        if (d(i) == 3) {
            y57 y57Var = (y57) f2cVar.g0.get(i - f2cVar.l0);
            g2c g2cVar = (g2c) view;
            if (i != f2cVar.m0 - 1) {
                z = true;
            } else {
                z = false;
            }
            g2cVar.b5 = z;
            i2 = ((e) k2cVar).currentAccount;
            long b2 = y57.b2(i2, y57Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = k2cVar.s.f(k2cVar.a, b2);
            if (f == null) {
                yc4.b("cant find topic " + b2);
                return;
            }
            g2cVar.g0(f, y57.B0(y57Var.k), y57Var, false, false);
            g2cVar.setTopicIcon(f);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        k2c k2cVar = this.c.w0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ?? g2cVar = new g2c(k2cVar, viewGroup.getContext(), true);
                    z = ((e) k2cVar).inPreviewMode;
                    g2cVar.l0 = z;
                    frameLayout = g2cVar;
                } else {
                    uj4.l("unsupported view type");
                    return null;
                }
            } else {
                frameLayout = new q0c(viewGroup.getContext());
            }
        } else {
            frameLayout = new m65(viewGroup.getContext(), null);
        }
        frameLayout.setLayoutParams(new z99(-1, -2));
        return new na9(frameLayout);
    }
}
