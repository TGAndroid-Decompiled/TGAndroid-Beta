package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cz5 extends tb9 {
    public final Context c;
    public final dz5 d;

    public cz5(dz5 dz5Var, Context context) {
        this.d = dz5Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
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
    public final void t(zc9 zc9Var, int i) {
        TLObject M0;
        String str;
        dz5 dz5Var = this.d;
        long B1 = z77.B1((TLRPC.Peer) dz5Var.o1.get(i));
        int i2 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i3 = dz5Var.a;
        if (i2 > 0) {
            M0 = fg7.s1(i3).X1(Long.valueOf(B1));
            str = ue6.M0(2131742988, null);
        } else {
            M0 = fg7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        int i4 = dz5Var.r1;
        View view = zc9Var.a;
        boolean z = false;
        if (i4 == 0) {
            mja mjaVar = (mja) view;
            if (B1 == z77.B1(dz5Var.s1)) {
                z = true;
            }
            mjaVar.c(B1, z, null);
            return;
        }
        ag5 ag5Var = (ag5) view;
        if (i != b() - 1) {
            z = true;
        }
        ag5Var.e(M0, null, str, z);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View ag5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            ag5Var = new mja(2, null, this.c);
            ag5Var.setLayoutParams(new lc9(gl.M(80.0f), gl.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            ag5Var = new ag5(2, 0, null, this.c, false, z);
        }
        return new zc9(ag5Var);
    }

    @Override
    public final void y(zc9 zc9Var) {
        long j;
        zc9Var.b();
        long B1 = z77.B1(this.d.s1);
        View view = zc9Var.a;
        boolean z = true;
        if (view instanceof ag5) {
            ag5 ag5Var = (ag5) view;
            Object object = ag5Var.getObject();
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
            ag5Var.c(z, false);
            return;
        }
        mja mjaVar = (mja) view;
        if (B1 != mjaVar.getCurrentDialog()) {
            z = false;
        }
        mjaVar.b(z, false);
    }
}
