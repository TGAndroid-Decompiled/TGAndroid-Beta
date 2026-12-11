package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k42 extends xe9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public j42 f;
    public int h;
    public final o42 n;

    public k42(o42 o42Var, Context context) {
        this.n = o42Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 0) {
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
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        TLRPC.User user;
        if (zf9Var.f == 0) {
            n42 n42Var = (n42) zf9Var.a;
            if (i != b() - 2) {
                z = true;
            } else {
                z = false;
            }
            Object E = E(i);
            if (E instanceof mx2) {
                mx2 mx2Var = (mx2) E;
                user = mx2Var.m;
                if (user == null) {
                    n42Var.setCurrentId(mx2Var.a);
                    n42Var.a(null, (CharSequence) this.e.get(i - 1), new g42(mx2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                n42Var.a(user, (CharSequence) this.e.get(i - 1), new h42(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(e42.a(E));
            mi2 mi2Var = n42Var.d;
            if (mi2Var.getVisibility() != 0) {
                mi2Var.setVisibility(0);
            }
            mi2Var.a(containsKey, false);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View n42Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                n42Var = new View(context);
                n42Var.setTag(-33024);
            } else {
                n42Var = new View(context);
                n42Var.setLayoutParams(new lf9(-1, am.M(56.0f)));
                n42Var.setTag(-33024);
            }
        } else {
            n42Var = new n42(context, this.n.c);
        }
        return new zf9(n42Var);
    }
}
