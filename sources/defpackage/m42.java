package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class m42 extends cf9 {
    public final int r = njc.t0;
    public final Context s;
    public final s42 w;

    public m42(s42 s42Var, Context context) {
        this.w = s42Var;
        this.s = context;
    }

    @Override
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = sx2.r(i3).c0;
        ArrayList arrayList = sx2.r(i3).d0;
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
        HashMap hashMap = sx2.r(i4).c0;
        ArrayList arrayList = sx2.r(i4).d0;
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
        return sx2.r(this.r).d0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, ig9 ig9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) sx2.r(i3).c0.get(sx2.r(i3).d0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ig9 ig9Var) {
        TLRPC.User user;
        if (ig9Var.f == 0) {
            r42 r42Var = (r42) ig9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof px2) {
                px2 px2Var = (px2) O;
                user = px2Var.m;
                if (user == null) {
                    r42Var.setCurrentId(px2Var.a);
                    r42Var.a(null, sx2.m(0, px2Var.i, px2Var.j), new k42(px2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                r42Var.a(user, null, new l42(user, (byte) 0), z);
            }
            boolean containsKey = this.w.N.containsKey(i42.a(O));
            mi2 mi2Var = r42Var.d;
            if (mi2Var.getVisibility() != 0) {
                mi2Var.setVisibility(0);
            }
            mi2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View r42Var;
        Context context = this.s;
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
            r42Var = new r42(context, this.w.c);
        }
        return new ig9(r42Var);
    }
}
