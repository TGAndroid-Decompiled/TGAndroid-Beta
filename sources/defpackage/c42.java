package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class c42 extends wh9 {
    public final int r = znc.t0;
    public final Context s;
    public final i42 w;

    public c42(i42 i42Var, Context context) {
        this.w = i42Var;
        this.s = context;
    }

    @Override
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = yx2.r(i3).c0;
        ArrayList arrayList = yx2.r(i3).d0;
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
        HashMap hashMap = yx2.r(i4).c0;
        ArrayList arrayList = yx2.r(i4).d0;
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
        return yx2.r(this.r).d0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, cj9 cj9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) yx2.r(i3).c0.get(yx2.r(i3).d0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, cj9 cj9Var) {
        TLRPC.User user;
        if (cj9Var.f == 0) {
            h42 h42Var = (h42) cj9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof vx2) {
                vx2 vx2Var = (vx2) O;
                user = vx2Var.m;
                if (user == null) {
                    h42Var.setCurrentId(vx2Var.a);
                    h42Var.a(null, yx2.m(0, vx2Var.i, vx2Var.j), new a42(vx2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                h42Var.a(user, null, new b42(user, (byte) 0), z);
            }
            boolean containsKey = this.w.N.containsKey(y32.a(O));
            yi2 yi2Var = h42Var.d;
            if (yi2Var.getVisibility() != 0) {
                yi2Var.setVisibility(0);
            }
            yi2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View h42Var;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                h42Var = new View(context);
                h42Var.setTag(-33024);
            } else {
                h42Var = new View(context);
                h42Var.setLayoutParams(new oi9(-1, bm.M(56.0f)));
                h42Var.setTag(-33024);
            }
        } else {
            h42Var = new h42(context, this.w.c);
        }
        return new cj9(h42Var);
    }
}
