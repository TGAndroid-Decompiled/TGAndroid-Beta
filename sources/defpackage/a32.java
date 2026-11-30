package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class a32 extends g99 {
    public final int r = pdc.t0;
    public final Context s;
    public final g32 w;

    public a32(g32 g32Var, Context context) {
        this.w = g32Var;
        this.s = context;
    }

    @Override
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = uv2.r(i3).c0;
        ArrayList arrayList = uv2.r(i3).d0;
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
        HashMap hashMap = uv2.r(i4).c0;
        ArrayList arrayList = uv2.r(i4).d0;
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
        return uv2.r(this.r).d0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, na9 na9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) uv2.r(i3).c0.get(uv2.r(i3).d0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, na9 na9Var) {
        TLRPC.User user;
        if (na9Var.f == 0) {
            f32 f32Var = (f32) na9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof rv2) {
                rv2 rv2Var = (rv2) O;
                user = rv2Var.m;
                if (user == null) {
                    f32Var.setCurrentId(rv2Var.a);
                    f32Var.a(null, uv2.m(0, rv2Var.i, rv2Var.j), new y22(rv2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                f32Var.a(user, null, new z22(user, (byte) 0), z);
            }
            boolean containsKey = this.w.x.containsKey(w22.a(O));
            xg2 xg2Var = f32Var.d;
            if (xg2Var.getVisibility() != 0) {
                xg2Var.setVisibility(0);
            }
            xg2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.R();
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View f32Var;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                f32Var = new View(context);
                f32Var.setTag(-33024);
            } else {
                f32Var = new View(context);
                f32Var.setLayoutParams(new z99(-1, gl.M(56.0f)));
                f32Var.setTag(-33024);
            }
        } else {
            f32Var = new f32(context, this.w.a);
        }
        return new na9(f32Var);
    }
}
