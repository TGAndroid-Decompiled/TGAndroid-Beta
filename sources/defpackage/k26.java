package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k26 extends zf9 {
    public final Context c;
    public final l26 d;

    public k26(l26 l26Var, Context context) {
        this.d = l26Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.o1.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        TLObject M0;
        String str;
        l26 l26Var = this.d;
        long C1 = xa7.C1((TLRPC.Peer) l26Var.o1.get(i));
        int i2 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i3 = l26Var.a;
        if (i2 > 0) {
            M0 = ij7.s1(i3).X1(Long.valueOf(C1));
            str = fi6.M0(2131742903, null);
        } else {
            M0 = ij7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        int i4 = l26Var.r1;
        View view = bh9Var.a;
        boolean z = false;
        if (i4 == 0) {
            tna tnaVar = (tna) view;
            if (C1 == xa7.C1(l26Var.s1)) {
                z = true;
            }
            tnaVar.c(C1, z, null);
            return;
        }
        hj5 hj5Var = (hj5) view;
        if (i != b() - 1) {
            z = true;
        }
        hj5Var.e(M0, null, str, z);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View hj5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            hj5Var = new tna(2, null, this.c);
            hj5Var.setLayoutParams(new ng9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            hj5Var = new hj5(2, 0, null, this.c, false, z);
        }
        return new bh9(hj5Var);
    }

    @Override
    public final void y(bh9 bh9Var) {
        long j;
        bh9Var.b();
        long C1 = xa7.C1(this.d.s1);
        View view = bh9Var.a;
        boolean z = true;
        if (view instanceof hj5) {
            hj5 hj5Var = (hj5) view;
            Object object = hj5Var.getObject();
            if (object != null) {
                if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = ((TLRPC.User) object).id;
                }
            } else {
                j = 0;
            }
            if (C1 != j) {
                z = false;
            }
            hj5Var.c(z, false);
            return;
        }
        tna tnaVar = (tna) view;
        if (C1 != tnaVar.getCurrentDialog()) {
            z = false;
        }
        tnaVar.b(z, false);
    }
}
