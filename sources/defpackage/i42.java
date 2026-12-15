package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class i42 extends yf9 {
    public final int r = dlc.t0;
    public final Context s;
    public final o42 w;

    public i42(o42 o42Var, Context context) {
        this.w = o42Var;
        this.s = context;
    }

    @Override
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = by2.r(i3).c0;
        ArrayList arrayList = by2.r(i3).d0;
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
        HashMap hashMap = by2.r(i4).c0;
        ArrayList arrayList = by2.r(i4).d0;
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
        return by2.r(this.r).d0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, eh9 eh9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) by2.r(i3).c0.get(by2.r(i3).d0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, eh9 eh9Var) {
        TLRPC.User user;
        if (eh9Var.f == 0) {
            n42 n42Var = (n42) eh9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof yx2) {
                yx2 yx2Var = (yx2) O;
                user = yx2Var.m;
                if (user == null) {
                    n42Var.setCurrentId(yx2Var.a);
                    n42Var.a(null, by2.m(0, yx2Var.i, yx2Var.j), new g42(yx2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                n42Var.a(user, null, new h42(user, (byte) 0), z);
            }
            boolean containsKey = this.w.N.containsKey(e42.a(O));
            yi2 yi2Var = n42Var.d;
            if (yi2Var.getVisibility() != 0) {
                yi2Var.setVisibility(0);
            }
            yi2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.g0();
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View n42Var;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                n42Var = new View(context);
                n42Var.setTag(-33024);
            } else {
                n42Var = new View(context);
                n42Var.setLayoutParams(new qg9(-1, bm.M(56.0f)));
                n42Var.setTag(-33024);
            }
        } else {
            n42Var = new n42(context, this.w.c);
        }
        return new eh9(n42Var);
    }
}
