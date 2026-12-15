package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p26 extends fg9 {
    public final Context c;
    public final q26 d;

    public p26(q26 q26Var, Context context) {
        this.d = q26Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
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
    public final void t(hh9 hh9Var, int i) {
        TLObject M0;
        String str;
        q26 q26Var = this.d;
        long C1 = db7.C1((TLRPC.Peer) q26Var.o1.get(i));
        int i2 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i3 = q26Var.a;
        if (i2 > 0) {
            M0 = oj7.s1(i3).X1(Long.valueOf(C1));
            str = ki6.M0(2131742903, null);
        } else {
            M0 = oj7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        int i4 = q26Var.r1;
        View view = hh9Var.a;
        boolean z = false;
        if (i4 == 0) {
            zna znaVar = (zna) view;
            if (C1 == db7.C1(q26Var.s1)) {
                z = true;
            }
            znaVar.c(C1, z, null);
            return;
        }
        mj5 mj5Var = (mj5) view;
        if (i != b() - 1) {
            z = true;
        }
        mj5Var.e(M0, null, str, z);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View mj5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            mj5Var = new zna(2, null, this.c);
            mj5Var.setLayoutParams(new tg9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            mj5Var = new mj5(2, 0, null, this.c, false, z);
        }
        return new hh9(mj5Var);
    }

    @Override
    public final void y(hh9 hh9Var) {
        long j;
        hh9Var.b();
        long C1 = db7.C1(this.d.s1);
        View view = hh9Var.a;
        boolean z = true;
        if (view instanceof mj5) {
            mj5 mj5Var = (mj5) view;
            Object object = mj5Var.getObject();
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
            mj5Var.c(z, false);
            return;
        }
        zna znaVar = (zna) view;
        if (C1 != znaVar.getCurrentDialog()) {
            z = false;
        }
        znaVar.b(z, false);
    }
}
