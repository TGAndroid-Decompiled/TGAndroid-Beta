package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class ib2 extends lc9 {
    public final jb2 c;

    public ib2(jb2 jb2Var) {
        this.c = jb2Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i <= this.c.i3.O.size()) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        jb2 jb2Var = this.c;
        kb2 kb2Var = jb2Var.i3;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((grb) view).setText(qf6.M0(2131743282, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) kb2Var.O.get(i - 1);
            tf1 tf1Var = (tf1) view;
            if (tf1Var.I) {
                kb2Var.P = null;
            }
            if (i >= kb2Var.O.size()) {
                z = false;
            }
            tf1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                kb2Var.P = tf1Var;
                return;
            }
            return;
        }
        hj5 hj5Var = (hj5) view;
        uub.h(wtb.d6, jb2Var.o2, hj5Var);
        hj5Var.setText(qf6.M0(2131743283, null));
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        jb2 jb2Var = this.c;
        stb stbVar = jb2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new pd9(new grb(12, stbVar, jb2Var.getContext()));
            }
            return new pd9(new pf1(this, jb2Var.getContext(), stbVar));
        }
        return new pd9(new hj5(jb2Var.getContext(), stbVar));
    }
}
