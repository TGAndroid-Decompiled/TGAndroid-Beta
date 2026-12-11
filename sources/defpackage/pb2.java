package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class pb2 extends xe9 {
    public final qb2 c;

    public pb2(qb2 qb2Var) {
        this.c = qb2Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.j3.O.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i <= this.c.j3.O.size()) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        qb2 qb2Var = this.c;
        rb2 rb2Var = qb2Var.j3;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((rtb) view).setText(jh6.M0(2131743217, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) rb2Var.O.get(i - 1);
            ag1 ag1Var = (ag1) view;
            if (ag1Var.I) {
                rb2Var.P = null;
            }
            if (i >= rb2Var.O.size()) {
                z = false;
            }
            ag1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                rb2Var.P = ag1Var;
                return;
            }
            return;
        }
        yk5 yk5Var = (yk5) view;
        hxb.h(jwb.d6, qb2Var.o2, yk5Var);
        yk5Var.setText(jh6.M0(2131743218, null));
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        qb2 qb2Var = this.c;
        ewb ewbVar = qb2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new zf9(new rtb(12, ewbVar, qb2Var.getContext()));
            }
            return new zf9(new wf1(this, qb2Var.getContext(), ewbVar));
        }
        return new zf9(new yk5(qb2Var.getContext(), ewbVar));
    }
}
