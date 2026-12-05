package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h06 extends sd9 {
    public final Context c;
    public final i06 d;

    public h06(i06 i06Var, Context context) {
        this.d = i06Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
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
    public final void t(ue9 ue9Var, int i) {
        TLObject M0;
        String str;
        i06 i06Var = this.d;
        long C1 = e97.C1((TLRPC.Peer) i06Var.o1.get(i));
        int i2 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i3 = i06Var.a;
        if (i2 > 0) {
            M0 = kh7.s1(i3).X1(Long.valueOf(C1));
            str = ag6.M0(2131742942, null);
        } else {
            M0 = kh7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        int i4 = i06Var.r1;
        View view = ue9Var.a;
        boolean z = false;
        if (i4 == 0) {
            ila ilaVar = (ila) view;
            if (C1 == e97.C1(i06Var.s1)) {
                z = true;
            }
            ilaVar.c(C1, z, null);
            return;
        }
        dh5 dh5Var = (dh5) view;
        if (i != b() - 1) {
            z = true;
        }
        dh5Var.e(M0, null, str, z);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View dh5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            dh5Var = new ila(2, null, this.c);
            dh5Var.setLayoutParams(new ge9(pl.M(80.0f), pl.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            dh5Var = new dh5(2, 0, null, this.c, false, z);
        }
        return new ue9(dh5Var);
    }

    @Override
    public final void y(ue9 ue9Var) {
        long j;
        ue9Var.b();
        long C1 = e97.C1(this.d.s1);
        View view = ue9Var.a;
        boolean z = true;
        if (view instanceof dh5) {
            dh5 dh5Var = (dh5) view;
            Object object = dh5Var.getObject();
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
            dh5Var.c(z, false);
            return;
        }
        ila ilaVar = (ila) view;
        if (C1 != ilaVar.getCurrentDialog()) {
            z = false;
        }
        ilaVar.b(z, false);
    }
}
