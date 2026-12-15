package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m26 extends cg9 {
    public final Context c;
    public final n26 d;

    public m26(n26 n26Var, Context context) {
        this.d = n26Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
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
    public final void t(eh9 eh9Var, int i) {
        TLObject M0;
        String str;
        n26 n26Var = this.d;
        long C1 = ab7.C1((TLRPC.Peer) n26Var.o1.get(i));
        int i2 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i3 = n26Var.a;
        if (i2 > 0) {
            M0 = lj7.s1(i3).X1(Long.valueOf(C1));
            str = hi6.M0(2131742903, null);
        } else {
            M0 = lj7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        int i4 = n26Var.r1;
        View view = eh9Var.a;
        boolean z = false;
        if (i4 == 0) {
            wna wnaVar = (wna) view;
            if (C1 == ab7.C1(n26Var.s1)) {
                z = true;
            }
            wnaVar.c(C1, z, null);
            return;
        }
        jj5 jj5Var = (jj5) view;
        if (i != b() - 1) {
            z = true;
        }
        jj5Var.e(M0, null, str, z);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View jj5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            jj5Var = new wna(2, null, this.c);
            jj5Var.setLayoutParams(new qg9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            jj5Var = new jj5(2, 0, null, this.c, false, z);
        }
        return new eh9(jj5Var);
    }

    @Override
    public final void y(eh9 eh9Var) {
        long j;
        eh9Var.b();
        long C1 = ab7.C1(this.d.s1);
        View view = eh9Var.a;
        boolean z = true;
        if (view instanceof jj5) {
            jj5 jj5Var = (jj5) view;
            Object object = jj5Var.getObject();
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
            jj5Var.c(z, false);
            return;
        }
        wna wnaVar = (wna) view;
        if (C1 != wnaVar.getCurrentDialog()) {
            z = false;
        }
        wnaVar.b(z, false);
    }
}
