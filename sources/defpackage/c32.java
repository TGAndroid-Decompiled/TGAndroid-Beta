package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c32 extends k99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public b32 f;
    public int h;
    public final g32 n;

    public c32(g32 g32Var, Context context) {
        this.n = g32Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        if (i2 >= 0 && i2 < this.d.size()) {
            return this.d.get(i2);
        }
        return null;
    }

    @Override
    public final int b() {
        return this.d.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == b() - 1) {
            return 2;
        }
        return 0;
    }

    @Override
    public final void f() {
        super.f();
        this.n.R();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        TLRPC.User user;
        if (na9Var.f == 0) {
            f32 f32Var = (f32) na9Var.a;
            if (i != b() - 2) {
                z = true;
            } else {
                z = false;
            }
            Object E = E(i);
            if (E instanceof rv2) {
                rv2 rv2Var = (rv2) E;
                user = rv2Var.m;
                if (user == null) {
                    f32Var.setCurrentId(rv2Var.a);
                    f32Var.a(null, (CharSequence) this.e.get(i - 1), new y22(rv2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                f32Var.a(user, (CharSequence) this.e.get(i - 1), new z22(user, (byte) 1), z);
            }
            boolean containsKey = this.n.x.containsKey(w22.a(E));
            xg2 xg2Var = f32Var.d;
            if (xg2Var.getVisibility() != 0) {
                xg2Var.setVisibility(0);
            }
            xg2Var.a(containsKey, false);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View f32Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                f32Var = new View(context);
                f32Var.setTag(-33024);
            } else {
                f32Var = new View(context);
                f32Var.setLayoutParams(new z99(-1, gl.M(56.0f)));
                f32Var.setTag(-33024);
            }
        } else {
            f32Var = new f32(context, this.n.a);
        }
        return new na9(f32Var);
    }
}
