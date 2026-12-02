package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f42 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public e42 f;
    public int h;
    public final j42 n;

    public f42(j42 j42Var, Context context) {
        this.n = j42Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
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
        this.n.f0();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        TLRPC.User user;
        if (pd9Var.f == 0) {
            i42 i42Var = (i42) pd9Var.a;
            if (i != b() - 2) {
                z = true;
            } else {
                z = false;
            }
            Object E = E(i);
            if (E instanceof fx2) {
                fx2 fx2Var = (fx2) E;
                user = fx2Var.m;
                if (user == null) {
                    i42Var.setCurrentId(fx2Var.a);
                    i42Var.a(null, (CharSequence) this.e.get(i - 1), new b42(fx2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                i42Var.a(user, (CharSequence) this.e.get(i - 1), new c42(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(z32.a(E));
            di2 di2Var = i42Var.d;
            if (di2Var.getVisibility() != 0) {
                di2Var.setVisibility(0);
            }
            di2Var.a(containsKey, false);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View i42Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                i42Var = new View(context);
                i42Var.setTag(-33024);
            } else {
                i42Var = new View(context);
                i42Var.setLayoutParams(new bd9(-1, ol.M(56.0f)));
                i42Var.setTag(-33024);
            }
        } else {
            i42Var = new i42(context, this.n.c);
        }
        return new pd9(i42Var);
    }
}
