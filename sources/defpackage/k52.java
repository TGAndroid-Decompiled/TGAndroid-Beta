package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class k52 extends wm9 {
    public final int r = ztc.w0;
    public final Context s;
    public final q52 w;

    public k52(q52 q52Var, Context context) {
        this.w = q52Var;
        this.s = context;
    }

    @Override
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = gz2.r(i3).f0;
        ArrayList arrayList = gz2.r(i3).g0;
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
        HashMap hashMap = gz2.r(i4).f0;
        ArrayList arrayList = gz2.r(i4).g0;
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
        return gz2.r(this.r).g0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, co9 co9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) gz2.r(i3).f0.get(gz2.r(i3).g0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, co9 co9Var) {
        TLRPC.User user;
        if (co9Var.f == 0) {
            p52 p52Var = (p52) co9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof dz2) {
                dz2 dz2Var = (dz2) O;
                user = dz2Var.m;
                if (user == null) {
                    p52Var.setCurrentId(dz2Var.a);
                    p52Var.a(null, gz2.m(0, dz2Var.i, dz2Var.j), new i52(dz2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                p52Var.a(user, null, new j52(user, (byte) 0), z);
            }
            boolean containsKey = this.w.Q.containsKey(g52.a(O));
            ck2 ck2Var = p52Var.d;
            if (ck2Var.getVisibility() != 0) {
                ck2Var.setVisibility(0);
            }
            ck2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View p52Var;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                p52Var = new View(context);
                p52Var.setTag(-33024);
            } else {
                p52Var = new View(context);
                p52Var.setLayoutParams(new on9(-1, cm.M(56.0f)));
                p52Var.setTag(-33024);
            }
        } else {
            p52Var = new p52(context, this.w.c);
        }
        return new co9(p52Var);
    }
}
