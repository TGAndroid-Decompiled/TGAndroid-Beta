package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u76 extends an9 {
    public final Context c;
    public final v76 d;

    public u76(v76 v76Var, Context context) {
        this.d = v76Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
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
    public final void t(co9 co9Var, int i) {
        TLObject M0;
        String str;
        v76 v76Var = this.d;
        long C1 = ug7.C1((TLRPC.Peer) v76Var.r1.get(i));
        int i2 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i3 = v76Var.a;
        if (i2 > 0) {
            M0 = ep7.s1(i3).X1(Long.valueOf(C1));
            str = on6.M0(2131742867, null);
        } else {
            M0 = ep7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        int i4 = v76Var.u1;
        View view = co9Var.a;
        boolean z = false;
        if (i4 == 0) {
            xva xvaVar = (xva) view;
            if (C1 == ug7.C1(v76Var.v1)) {
                z = true;
            }
            xvaVar.c(C1, z, null);
            return;
        }
        fo5 fo5Var = (fo5) view;
        if (i != b() - 1) {
            z = true;
        }
        fo5Var.e(M0, null, str, z);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View fo5Var;
        int i2 = this.d.u1;
        if (i2 == 0) {
            fo5Var = new xva(2, null, this.c);
            fo5Var.setLayoutParams(new on9(cm.M(80.0f), cm.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            fo5Var = new fo5(2, 0, null, this.c, false, z);
        }
        return new co9(fo5Var);
    }

    @Override
    public final void y(co9 co9Var) {
        long j;
        co9Var.b();
        long C1 = ug7.C1(this.d.v1);
        View view = co9Var.a;
        boolean z = true;
        if (view instanceof fo5) {
            fo5 fo5Var = (fo5) view;
            Object object = fo5Var.getObject();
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
            fo5Var.c(z, false);
            return;
        }
        xva xvaVar = (xva) view;
        if (C1 != xvaVar.getCurrentDialog()) {
            z = false;
        }
        xvaVar.b(z, false);
    }
}
