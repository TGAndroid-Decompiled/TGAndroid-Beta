package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class rb2 extends ai9 {
    public final sb2 c;

    public rb2(sb2 sb2Var) {
        this.c = sb2Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 1) {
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
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        sb2 sb2Var = this.c;
        tb2 tb2Var = sb2Var.i3;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        if (i4 != 0) {
            boolean z = true;
            if (i4 != 1) {
                if (i4 == 2) {
                    wxb wxbVar = (wxb) view;
                    if (tb2Var.r0) {
                        i3 = 2131752402;
                    } else {
                        i3 = 2131743120;
                    }
                    wxbVar.setText(wi6.M0(i3, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) tb2Var.O.get(i - 1);
            bg1 bg1Var = (bg1) view;
            if (bg1Var.J) {
                tb2Var.P = null;
            }
            bg1Var.F = !tb2Var.r0;
            if (i >= tb2Var.O.size()) {
                z = false;
            }
            bg1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                tb2Var.P = bg1Var;
                return;
            }
            return;
        }
        jm5 jm5Var = (jm5) view;
        r1c.h(p0c.X5, sb2Var.o2, jm5Var);
        if (tb2Var.r0) {
            i2 = 2131752403;
        } else {
            i2 = 2131743121;
        }
        jm5Var.setText(wi6.M0(i2, null));
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        sb2 sb2Var = this.c;
        k0c k0cVar = sb2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new cj9(new wxb(12, k0cVar, sb2Var.getContext()));
            }
            return new cj9(new xf1(this, sb2Var.getContext(), k0cVar));
        }
        return new cj9(new jm5(sb2Var.getContext(), k0cVar));
    }
}
