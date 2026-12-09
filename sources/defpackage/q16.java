package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q16 extends gf9 {
    public final Context c;
    public final r16 d;

    public q16(r16 r16Var, Context context) {
        this.d = r16Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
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
    public final void t(ig9 ig9Var, int i) {
        TLObject M0;
        String str;
        r16 r16Var = this.d;
        long C1 = pa7.C1((TLRPC.Peer) r16Var.o1.get(i));
        int i2 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i3 = r16Var.a;
        if (i2 > 0) {
            M0 = xi7.s1(i3).X1(Long.valueOf(C1));
            str = kh6.M0(2131742934, null);
        } else {
            M0 = xi7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        int i4 = r16Var.r1;
        View view = ig9Var.a;
        boolean z = false;
        if (i4 == 0) {
            qma qmaVar = (qma) view;
            if (C1 == pa7.C1(r16Var.s1)) {
                z = true;
            }
            qmaVar.c(C1, z, null);
            return;
        }
        ni5 ni5Var = (ni5) view;
        if (i != b() - 1) {
            z = true;
        }
        ni5Var.e(M0, null, str, z);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View ni5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            ni5Var = new qma(2, null, this.c);
            ni5Var.setLayoutParams(new uf9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            ni5Var = new ni5(2, 0, null, this.c, false, z);
        }
        return new ig9(ni5Var);
    }

    @Override
    public final void y(ig9 ig9Var) {
        long j;
        ig9Var.b();
        long C1 = pa7.C1(this.d.s1);
        View view = ig9Var.a;
        boolean z = true;
        if (view instanceof ni5) {
            ni5 ni5Var = (ni5) view;
            Object object = ni5Var.getObject();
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
            ni5Var.c(z, false);
            return;
        }
        qma qmaVar = (qma) view;
        if (C1 != qmaVar.getCurrentDialog()) {
            z = false;
        }
        qmaVar.b(z, false);
    }
}
