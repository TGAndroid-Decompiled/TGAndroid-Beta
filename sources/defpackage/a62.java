package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class a62 extends jo9 {
    public final int r = mfe.w0;
    public final Context s;
    public final g62 w;

    public a62(g62 g62Var, Context context) {
        this.w = g62Var;
        this.s = context;
    }

    @Override
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = b03.r(i3).f0;
        ArrayList arrayList = b03.r(i3).g0;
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
        HashMap hashMap = b03.r(i4).f0;
        ArrayList arrayList = b03.r(i4).g0;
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
        return b03.r(this.r).g0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, pp9 pp9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) b03.r(i3).f0.get(b03.r(i3).g0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, pp9 pp9Var) {
        TLRPC.User user;
        if (pp9Var.f == 0) {
            f62 f62Var = (f62) pp9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof yz2) {
                yz2 yz2Var = (yz2) O;
                user = yz2Var.m;
                if (user == null) {
                    f62Var.setCurrentId(yz2Var.a);
                    f62Var.a(null, b03.m(0, yz2Var.i, yz2Var.j), new y52(yz2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                f62Var.a(user, null, new z52(user, (byte) 0), z);
            }
            boolean containsKey = this.w.Q.containsKey(w52.a(O));
            wk2 wk2Var = f62Var.d;
            if (wk2Var.getVisibility() != 0) {
                wk2Var.setVisibility(0);
            }
            wk2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.g0();
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View f62Var;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                f62Var = new View(context);
                f62Var.setTag(-33024);
            } else {
                f62Var = new View(context);
                f62Var.setLayoutParams(new bp9(-1, an.M(56.0f)));
                f62Var.setTag(-33024);
            }
        } else {
            f62Var = new f62(context, this.w.c);
        }
        return new pp9(f62Var);
    }
}
