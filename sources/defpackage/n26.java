package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n26 extends dg9 {
    public final Context c;
    public final o26 d;

    public n26(o26 o26Var, Context context) {
        this.d = o26Var;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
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
    public final void t(fh9 fh9Var, int i) {
        TLObject M0;
        String str;
        o26 o26Var = this.d;
        long C1 = bb7.C1((TLRPC.Peer) o26Var.o1.get(i));
        int i2 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i3 = o26Var.a;
        if (i2 > 0) {
            M0 = mj7.s1(i3).X1(Long.valueOf(C1));
            str = ii6.M0(2131742903, null);
        } else {
            M0 = mj7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        int i4 = o26Var.r1;
        View view = fh9Var.a;
        boolean z = false;
        if (i4 == 0) {
            xna xnaVar = (xna) view;
            if (C1 == bb7.C1(o26Var.s1)) {
                z = true;
            }
            xnaVar.c(C1, z, null);
            return;
        }
        kj5 kj5Var = (kj5) view;
        if (i != b() - 1) {
            z = true;
        }
        kj5Var.e(M0, null, str, z);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View kj5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            kj5Var = new xna(2, null, this.c);
            kj5Var.setLayoutParams(new rg9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            kj5Var = new kj5(2, 0, null, this.c, false, z);
        }
        return new fh9(kj5Var);
    }

    @Override
    public final void y(fh9 fh9Var) {
        long j;
        fh9Var.b();
        long C1 = bb7.C1(this.d.s1);
        View view = fh9Var.a;
        boolean z = true;
        if (view instanceof kj5) {
            kj5 kj5Var = (kj5) view;
            Object object = kj5Var.getObject();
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
            kj5Var.c(z, false);
            return;
        }
        xna xnaVar = (xna) view;
        if (C1 != xnaVar.getCurrentDialog()) {
            z = false;
        }
        xnaVar.b(z, false);
    }
}
