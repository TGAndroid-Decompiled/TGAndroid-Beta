package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bx5 extends k99 {
    public final Context c;
    public final cx5 d;

    public bx5(cx5 cx5Var, Context context) {
        this.d = cx5Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.s1.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        TLObject M0;
        String str;
        cx5 cx5Var = this.d;
        long B1 = y57.B1((TLRPC.Peer) cx5Var.s1.get(i));
        int i2 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i3 = cx5Var.a;
        if (i2 > 0) {
            M0 = ce7.s1(i3).X1(Long.valueOf(B1));
            str = sc6.M0(2131742993, null);
        } else {
            M0 = ce7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        int i4 = cx5Var.v1;
        View view = na9Var.a;
        boolean z = false;
        if (i4 == 0) {
            aha ahaVar = (aha) view;
            if (B1 == y57.B1(cx5Var.w1)) {
                z = true;
            }
            ahaVar.c(B1, z, null);
            return;
        }
        zd5 zd5Var = (zd5) view;
        if (i != b() - 1) {
            z = true;
        }
        zd5Var.e(M0, null, str, z);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View zd5Var;
        int i2 = this.d.v1;
        if (i2 == 0) {
            zd5Var = new aha(2, null, this.c);
            zd5Var.setLayoutParams(new z99(gl.M(80.0f), gl.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            zd5Var = new zd5(2, 0, null, this.c, false, z);
        }
        return new na9(zd5Var);
    }

    @Override
    public final void y(na9 na9Var) {
        long j;
        na9Var.b();
        long B1 = y57.B1(this.d.w1);
        View view = na9Var.a;
        boolean z = true;
        if (view instanceof zd5) {
            zd5 zd5Var = (zd5) view;
            Object object = zd5Var.getObject();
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
            zd5Var.c(z, false);
            return;
        }
        aha ahaVar = (aha) view;
        if (B1 != ahaVar.getCurrentDialog()) {
            z = false;
        }
        ahaVar.b(z, false);
    }
}
