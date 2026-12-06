package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m06 extends be9 {
    public final Context c;
    public final n06 d;

    public m06(n06 n06Var, Context context) {
        this.d = n06Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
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
    public final void t(ef9 ef9Var, int i) {
        TLObject M0;
        String str;
        n06 n06Var = this.d;
        long C1 = k97.C1((TLRPC.Peer) n06Var.o1.get(i));
        int i2 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i3 = n06Var.a;
        if (i2 > 0) {
            M0 = qh7.s1(i3).X1(Long.valueOf(C1));
            str = fg6.M0(2131742943, null);
        } else {
            M0 = qh7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        int i4 = n06Var.r1;
        View view = ef9Var.a;
        boolean z = false;
        if (i4 == 0) {
            tla tlaVar = (tla) view;
            if (C1 == k97.C1(n06Var.s1)) {
                z = true;
            }
            tlaVar.c(C1, z, null);
            return;
        }
        jh5 jh5Var = (jh5) view;
        if (i != b() - 1) {
            z = true;
        }
        jh5Var.e(M0, null, str, z);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View jh5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            jh5Var = new tla(2, null, this.c);
            jh5Var.setLayoutParams(new qe9(ul.M(80.0f), ul.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            jh5Var = new jh5(2, 0, null, this.c, false, z);
        }
        return new ef9(jh5Var);
    }

    @Override
    public final void y(ef9 ef9Var) {
        long j;
        ef9Var.b();
        long C1 = k97.C1(this.d.s1);
        View view = ef9Var.a;
        boolean z = true;
        if (view instanceof jh5) {
            jh5 jh5Var = (jh5) view;
            Object object = jh5Var.getObject();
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
            jh5Var.c(z, false);
            return;
        }
        tla tlaVar = (tla) view;
        if (C1 != tlaVar.getCurrentDialog()) {
            z = false;
        }
        tlaVar.b(z, false);
    }
}
