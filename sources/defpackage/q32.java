package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class q32 extends ob9 {
    public final int r = bgc.t0;
    public final Context s;
    public final w32 w;

    public q32(w32 w32Var, Context context) {
        this.w = w32Var;
        this.s = context;
    }

    @Override
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = pw2.r(i3).c0;
        ArrayList arrayList = pw2.r(i3).d0;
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
        HashMap hashMap = pw2.r(i4).c0;
        ArrayList arrayList = pw2.r(i4).d0;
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
        return pw2.r(this.r).d0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, yc9 yc9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) pw2.r(i3).c0.get(pw2.r(i3).d0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, yc9 yc9Var) {
        TLRPC.User user;
        if (yc9Var.f == 0) {
            v32 v32Var = (v32) yc9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof mw2) {
                mw2 mw2Var = (mw2) O;
                user = mw2Var.m;
                if (user == null) {
                    v32Var.setCurrentId(mw2Var.a);
                    v32Var.a(null, pw2.m(0, mw2Var.i, mw2Var.j), new o32(mw2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                v32Var.a(user, null, new p32(user, (byte) 0), z);
            }
            boolean containsKey = this.w.N.containsKey(m32.a(O));
            qh2 qh2Var = v32Var.d;
            if (qh2Var.getVisibility() != 0) {
                qh2Var.setVisibility(0);
            }
            qh2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View v32Var;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                v32Var = new View(context);
                v32Var.setTag(-33024);
            } else {
                v32Var = new View(context);
                v32Var.setLayoutParams(new kc9(-1, gl.M(56.0f)));
                v32Var.setTag(-33024);
            }
        } else {
            v32Var = new v32(context, this.w.c);
        }
        return new yc9(v32Var);
    }
}
