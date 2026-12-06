package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k42 extends be9 {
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
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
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
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        TLRPC.User user;
        if (ef9Var.f == 0) {
            n42 n42Var = (n42) ef9Var.a;
            if (i != b() - 2) {
                z = true;
            } else {
                z = false;
            }
            Object E = E(i);
            if (E instanceof kx2) {
                kx2 kx2Var = (kx2) E;
                user = kx2Var.m;
                if (user == null) {
                    n42Var.setCurrentId(kx2Var.a);
                    n42Var.a(null, (CharSequence) this.e.get(i - 1), new g42(kx2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                n42Var.a(user, (CharSequence) this.e.get(i - 1), new h42(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(e42.a(E));
            ii2 ii2Var = n42Var.d;
            if (ii2Var.getVisibility() != 0) {
                ii2Var.setVisibility(0);
            }
            ii2Var.a(containsKey, false);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View n42Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                n42Var = new View(context);
                n42Var.setTag(-33024);
            } else {
                n42Var = new View(context);
                n42Var.setLayoutParams(new qe9(-1, ul.M(56.0f)));
                n42Var.setTag(-33024);
            }
        } else {
            n42Var = new n42(context, this.n.c);
        }
        return new ef9(n42Var);
    }
}
