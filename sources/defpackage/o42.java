package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class o42 extends gf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public n42 f;
    public int h;
    public final s42 n;

    public o42(s42 s42Var, Context context) {
        this.n = s42Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 0) {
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
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        TLRPC.User user;
        if (ig9Var.f == 0) {
            r42 r42Var = (r42) ig9Var.a;
            if (i != b() - 2) {
                z = true;
            } else {
                z = false;
            }
            Object E = E(i);
            if (E instanceof px2) {
                px2 px2Var = (px2) E;
                user = px2Var.m;
                if (user == null) {
                    r42Var.setCurrentId(px2Var.a);
                    r42Var.a(null, (CharSequence) this.e.get(i - 1), new k42(px2Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                r42Var.a(user, (CharSequence) this.e.get(i - 1), new l42(user, (byte) 1), z);
            }
            boolean containsKey = this.n.N.containsKey(i42.a(E));
            mi2 mi2Var = r42Var.d;
            if (mi2Var.getVisibility() != 0) {
                mi2Var.setVisibility(0);
            }
            mi2Var.a(containsKey, false);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View r42Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                r42Var = new View(context);
                r42Var.setTag(-33024);
            } else {
                r42Var = new View(context);
                r42Var.setLayoutParams(new uf9(-1, bm.M(56.0f)));
                r42Var.setTag(-33024);
            }
        } else {
            r42Var = new r42(context, this.n.c);
        }
        return new ig9(r42Var);
    }
}
