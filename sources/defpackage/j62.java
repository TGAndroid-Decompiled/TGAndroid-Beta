package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class j62 extends to9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public i62 f;
    public int h;
    public final n62 n;

    public j62(n62 n62Var, Context context) {
        this.n = n62Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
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
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        TLRPC.User user;
        if (vp9Var.f == 0) {
            m62 m62Var = (m62) vp9Var.a;
            if (i != b() - 2) {
                z = true;
            } else {
                z = false;
            }
            Object E = E(i);
            if (E instanceof g03) {
                g03 g03Var = (g03) E;
                user = g03Var.m;
                if (user == null) {
                    m62Var.setCurrentId(g03Var.a);
                    m62Var.a(null, (CharSequence) this.e.get(i - 1), new f62(g03Var, (byte) 1), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) E;
            }
            if (user != null) {
                m62Var.a(user, (CharSequence) this.e.get(i - 1), new g62(user, (byte) 1), z);
            }
            boolean containsKey = this.n.Q.containsKey(d62.a(E));
            fl2 fl2Var = m62Var.d;
            if (fl2Var.getVisibility() != 0) {
                fl2Var.setVisibility(0);
            }
            fl2Var.a(containsKey, false);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View m62Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                m62Var = new View(context);
                m62Var.setTag(-33024);
            } else {
                m62Var = new View(context);
                m62Var.setLayoutParams(new hp9(-1, cn.M(56.0f)));
                m62Var.setTag(-33024);
            }
        } else {
            m62Var = new m62(context, this.n.c);
        }
        return new vp9(m62Var);
    }
}
