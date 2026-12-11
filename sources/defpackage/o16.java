package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o16 extends xe9 {
    public final Context c;
    public final p16 d;

    public o16(p16 p16Var, Context context) {
        this.d = p16Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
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
    public final void t(zf9 zf9Var, int i) {
        TLObject M0;
        String str;
        p16 p16Var = this.d;
        long C1 = ca7.C1((TLRPC.Peer) p16Var.o1.get(i));
        int i2 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i3 = p16Var.a;
        if (i2 > 0) {
            M0 = li7.s1(i3).X1(Long.valueOf(C1));
            str = jh6.M0(2131742920, null);
        } else {
            M0 = li7.s1(i3).M0(Long.valueOf(-C1));
            str = null;
        }
        int i4 = p16Var.r1;
        View view = zf9Var.a;
        boolean z = false;
        if (i4 == 0) {
            jma jmaVar = (jma) view;
            if (C1 == ca7.C1(p16Var.s1)) {
                z = true;
            }
            jmaVar.c(C1, z, null);
            return;
        }
        mi5 mi5Var = (mi5) view;
        if (i != b() - 1) {
            z = true;
        }
        mi5Var.e(M0, null, str, z);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View mi5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            mi5Var = new jma(2, null, this.c);
            mi5Var.setLayoutParams(new lf9(am.M(80.0f), am.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            mi5Var = new mi5(2, 0, null, this.c, false, z);
        }
        return new zf9(mi5Var);
    }

    @Override
    public final void y(zf9 zf9Var) {
        long j;
        zf9Var.b();
        long C1 = ca7.C1(this.d.s1);
        View view = zf9Var.a;
        boolean z = true;
        if (view instanceof mi5) {
            mi5 mi5Var = (mi5) view;
            Object object = mi5Var.getObject();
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
            mi5Var.c(z, false);
            return;
        }
        jma jmaVar = (jma) view;
        if (C1 != jmaVar.getCurrentDialog()) {
            z = false;
        }
        jmaVar.b(z, false);
    }
}
