package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ey5 extends qa9 {
    public final Context c;
    public final fy5 d;

    public ey5(fy5 fy5Var, Context context) {
        this.d = fy5Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.s1.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        TLObject M0;
        String str;
        fy5 fy5Var = this.d;
        long B1 = a77.B1((TLRPC.Peer) fy5Var.s1.get(i));
        int i2 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i3 = fy5Var.a;
        if (i2 > 0) {
            M0 = ef7.s1(i3).X1(Long.valueOf(B1));
            str = xd6.M0(2131742993, null);
        } else {
            M0 = ef7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        int i4 = fy5Var.v1;
        View view = ub9Var.a;
        boolean z = false;
        if (i4 == 0) {
            gia giaVar = (gia) view;
            if (B1 == a77.B1(fy5Var.w1)) {
                z = true;
            }
            giaVar.c(B1, z, null);
            return;
        }
        df5 df5Var = (df5) view;
        if (i != b() - 1) {
            z = true;
        }
        df5Var.e(M0, null, str, z);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View df5Var;
        int i2 = this.d.v1;
        if (i2 == 0) {
            df5Var = new gia(2, null, this.c);
            df5Var.setLayoutParams(new gb9(hl.M(80.0f), hl.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            df5Var = new df5(2, 0, null, this.c, false, z);
        }
        return new ub9(df5Var);
    }

    @Override
    public final void y(ub9 ub9Var) {
        long j;
        ub9Var.b();
        long B1 = a77.B1(this.d.w1);
        View view = ub9Var.a;
        boolean z = true;
        if (view instanceof df5) {
            df5 df5Var = (df5) view;
            Object object = df5Var.getObject();
            if (object != null) {
                if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = ((TLRPC.User) object).id;
                }
            } else {
                j = 0;
            }
            if (B1 != j) {
                z = false;
            }
            df5Var.c(z, false);
            return;
        }
        gia giaVar = (gia) view;
        if (B1 != giaVar.getCurrentDialog()) {
            z = false;
        }
        giaVar.b(z, false);
    }
}
