package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class h62 extends po9 {
    public final int r = hwc.w0;
    public final Context s;
    public final n62 w;

    public h62(n62 n62Var, Context context) {
        this.w = n62Var;
        this.s = context;
    }

    @Override
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = j03.r(i3).f0;
        ArrayList arrayList = j03.r(i3).g0;
        if (i2 < arrayList.size()) {
            return ((ArrayList) hashMap.get(arrayList.get(i2))).size();
        }
        return 0;
    }

    @Override
    public final Object O(int i, int i2) {
        if (i == 0) {
            return null;
        }
        int i3 = i - 1;
        int i4 = this.r;
        HashMap hashMap = j03.r(i4).f0;
        ArrayList arrayList = j03.r(i4).g0;
        if (i3 < arrayList.size()) {
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i3));
            if (i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    @Override
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i == R() - 1) {
            return 2;
        }
        return 0;
    }

    @Override
    public final int R() {
        return j03.r(this.r).g0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, vp9 vp9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) j03.r(i3).f0.get(j03.r(i3).g0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, vp9 vp9Var) {
        TLRPC.User user;
        if (vp9Var.f == 0) {
            m62 m62Var = (m62) vp9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof g03) {
                g03 g03Var = (g03) O;
                user = g03Var.m;
                if (user == null) {
                    m62Var.setCurrentId(g03Var.a);
                    m62Var.a(null, j03.m(0, g03Var.i, g03Var.j), new f62(g03Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                m62Var.a(user, null, new g62(user, (byte) 0), z);
            }
            boolean containsKey = this.w.Q.containsKey(d62.a(O));
            fl2 fl2Var = m62Var.d;
            if (fl2Var.getVisibility() != 0) {
                fl2Var.setVisibility(0);
            }
            fl2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View m62Var;
        Context context = this.s;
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
            m62Var = new m62(context, this.w.c);
        }
        return new vp9(m62Var);
    }
}
