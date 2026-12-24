package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a36 extends ai9 {
    public final Context c;
    public final b36 d;

    public a36(b36 b36Var, Context context) {
        this.d = b36Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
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
    public final void t(cj9 cj9Var, int i) {
        TLObject M0;
        String str;
        b36 b36Var = this.d;
        long F1 = fc7.F1((TLRPC.Peer) b36Var.o1.get(i));
        int i2 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        int i3 = b36Var.a;
        if (i2 > 0) {
            M0 = pk7.u1(i3).Z1(Long.valueOf(F1));
            str = wi6.M0(2131742822, null);
        } else {
            M0 = pk7.u1(i3).M0(Long.valueOf(-F1));
            str = null;
        }
        int i4 = b36Var.r1;
        View view = cj9Var.a;
        boolean z = false;
        if (i4 == 0) {
            wpa wpaVar = (wpa) view;
            if (F1 == fc7.F1(b36Var.s1)) {
                z = true;
            }
            wpaVar.c(F1, z, null);
            return;
        }
        xj5 xj5Var = (xj5) view;
        if (i != b() - 1) {
            z = true;
        }
        xj5Var.e(M0, null, str, z);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View xj5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            xj5Var = new wpa(2, null, this.c);
            xj5Var.setLayoutParams(new oi9(bm.M(80.0f), bm.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            xj5Var = new xj5(2, 0, null, this.c, false, z);
        }
        return new cj9(xj5Var);
    }

    @Override
    public final void y(cj9 cj9Var) {
        long j;
        cj9Var.b();
        long F1 = fc7.F1(this.d.s1);
        View view = cj9Var.a;
        boolean z = true;
        if (view instanceof xj5) {
            xj5 xj5Var = (xj5) view;
            Object object = xj5Var.getObject();
            if (object != null) {
                if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = ((TLRPC.User) object).id;
                }
            } else {
                j = 0;
            }
            if (F1 != j) {
                z = false;
            }
            xj5Var.c(z, false);
            return;
        }
        wpa wpaVar = (wpa) view;
        if (F1 != wpaVar.getCurrentDialog()) {
            z = false;
        }
        wpaVar.b(z, false);
    }
}
