package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class d42 extends od9 {
    public final int r = nic.t0;
    public final Context s;
    public final j42 w;

    public d42(j42 j42Var, Context context) {
        this.w = j42Var;
        this.s = context;
    }

    @Override
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = ix2.r(i3).c0;
        ArrayList arrayList = ix2.r(i3).d0;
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
        HashMap hashMap = ix2.r(i4).c0;
        ArrayList arrayList = ix2.r(i4).d0;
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
        return ix2.r(this.r).d0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, ue9 ue9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) ix2.r(i3).c0.get(ix2.r(i3).d0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ue9 ue9Var) {
        TLRPC.User user;
        if (ue9Var.f == 0) {
            i42 i42Var = (i42) ue9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof fx2) {
                fx2 fx2Var = (fx2) O;
                user = fx2Var.m;
                if (user == null) {
                    i42Var.setCurrentId(fx2Var.a);
                    i42Var.a(null, ix2.m(0, fx2Var.i, fx2Var.j), new b42(fx2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                i42Var.a(user, null, new c42(user, (byte) 0), z);
            }
            boolean containsKey = this.w.N.containsKey(z32.a(O));
            di2 di2Var = i42Var.d;
            if (di2Var.getVisibility() != 0) {
                di2Var.setVisibility(0);
            }
            di2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View i42Var;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                i42Var = new View(context);
                i42Var.setTag(-33024);
            } else {
                i42Var = new View(context);
                i42Var.setLayoutParams(new ge9(-1, pl.M(56.0f)));
                i42Var.setTag(-33024);
            }
        } else {
            i42Var = new i42(context, this.w.c);
        }
        return new ue9(i42Var);
    }
}
