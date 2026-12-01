package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dz5 extends sb9 {
    public final Context c;
    public final ez5 d;

    public dz5(ez5 ez5Var, Context context) {
        this.d = ez5Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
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
    public final void t(yc9 yc9Var, int i) {
        TLObject M0;
        String str;
        ez5 ez5Var = this.d;
        long B1 = a87.B1((TLRPC.Peer) ez5Var.o1.get(i));
        int i2 = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i3 = ez5Var.a;
        if (i2 > 0) {
            M0 = fg7.s1(i3).X1(Long.valueOf(B1));
            str = ve6.M0(2131742993, null);
        } else {
            M0 = fg7.s1(i3).M0(Long.valueOf(-B1));
            str = null;
        }
        int i4 = ez5Var.r1;
        View view = yc9Var.a;
        boolean z = false;
        if (i4 == 0) {
            lja ljaVar = (lja) view;
            if (B1 == a87.B1(ez5Var.s1)) {
                z = true;
            }
            ljaVar.c(B1, z, null);
            return;
        }
        bg5 bg5Var = (bg5) view;
        if (i != b() - 1) {
            z = true;
        }
        bg5Var.e(M0, null, str, z);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View bg5Var;
        int i2 = this.d.r1;
        if (i2 == 0) {
            bg5Var = new lja(2, null, this.c);
            bg5Var.setLayoutParams(new kc9(gl.M(80.0f), gl.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            bg5Var = new bg5(2, 0, null, this.c, false, z);
        }
        return new yc9(bg5Var);
    }

    @Override
    public final void y(yc9 yc9Var) {
        long j;
        yc9Var.b();
        long B1 = a87.B1(this.d.s1);
        View view = yc9Var.a;
        boolean z = true;
        if (view instanceof bg5) {
            bg5 bg5Var = (bg5) view;
            Object object = bg5Var.getObject();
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
            bg5Var.c(z, false);
            return;
        }
        lja ljaVar = (lja) view;
        if (B1 != ljaVar.getCurrentDialog()) {
            z = false;
        }
        ljaVar.b(z, false);
    }
}
