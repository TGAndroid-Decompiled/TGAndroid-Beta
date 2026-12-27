package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u86 extends no9 {
    public final Context c;
    public final v86 d;

    public u86(v86 v86Var, Context context) {
        this.d = v86Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.r1.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        TLObject O0;
        String str;
        v86 v86Var = this.d;
        long F1 = vh7.F1((TLRPC.Peer) v86Var.r1.get(i));
        int i2 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        int i3 = v86Var.a;
        if (i2 > 0) {
            O0 = kq7.w1(i3).b2(Long.valueOf(F1));
            str = qo6.M0(2131742794, null);
        } else {
            O0 = kq7.w1(i3).O0(Long.valueOf(-F1));
            str = null;
        }
        int i4 = v86Var.u1;
        View view = pp9Var.a;
        boolean z = false;
        if (i4 == 0) {
            exa exaVar = (exa) view;
            if (F1 == vh7.F1(v86Var.v1)) {
                z = true;
            }
            exaVar.c(F1, z, null);
            return;
        }
        dp5 dp5Var = (dp5) view;
        if (i != b() - 1) {
            z = true;
        }
        dp5Var.e(O0, null, str, z);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View dp5Var;
        int i2 = this.d.u1;
        if (i2 == 0) {
            dp5Var = new exa(2, null, this.c);
            dp5Var.setLayoutParams(new bp9(an.M(80.0f), an.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            dp5Var = new dp5(2, 0, null, this.c, false, z);
        }
        return new pp9(dp5Var);
    }

    @Override
    public final void y(pp9 pp9Var) {
        long j;
        pp9Var.b();
        long F1 = vh7.F1(this.d.v1);
        View view = pp9Var.a;
        boolean z = true;
        if (view instanceof dp5) {
            dp5 dp5Var = (dp5) view;
            Object object = dp5Var.getObject();
            if (object != null) {
                if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = ((TLRPC.User) object).id;
                }
            } else {
                j = 0;
            }
            if (F1 != j) {
                z = false;
            }
            dp5Var.c(z, false);
            return;
        }
        exa exaVar = (exa) view;
        if (F1 != exaVar.getCurrentDialog()) {
            z = false;
        }
        exaVar.b(z, false);
    }
}
