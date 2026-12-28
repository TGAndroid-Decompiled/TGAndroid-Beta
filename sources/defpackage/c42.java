package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
public final class c42 extends ff9 {
    public final int r = b6f.w0;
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
        HashMap hashMap = hx2.r(i3).f0;
        ArrayList arrayList = hx2.r(i3).g0;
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
        HashMap hashMap = hx2.r(i4).f0;
        ArrayList arrayList = hx2.r(i4).g0;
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
        return hx2.r(this.r).g0.size() + 2;
    }

    @Override
    public final boolean V(int i, int i2, kg9 kg9Var) {
        if (i != 0 && i != R() - 1) {
            int i3 = this.r;
            if (i2 < ((ArrayList) hx2.r(i3).f0.get(hx2.r(i3).g0.get(i - 1))).size()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, kg9 kg9Var) {
        qzc qzcVar;
        if (kg9Var.f == 0) {
            h42 h42Var = (h42) kg9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof ex2) {
                ex2 ex2Var = (ex2) O;
                qzcVar = ex2Var.m;
                if (qzcVar == null) {
                    h42Var.setCurrentId(ex2Var.a);
                    h42Var.a(null, hx2.m(0, ex2Var.i, ex2Var.j), new a42(ex2Var, (byte) 0), z);
                    qzcVar = null;
                }
            } else {
                qzcVar = (qzc) O;
            }
            if (qzcVar != null) {
                h42Var.a(qzcVar, null, new b42(qzcVar, (byte) 0), z);
            }
            boolean containsKey = this.w.Q.containsKey(y32.a(O));
            ji2 ji2Var = h42Var.d;
            if (ji2Var.getVisibility() != 0) {
                ji2Var.setVisibility(0);
            }
            ji2Var.a(containsKey, false);
        }
    }

    @Override
    public final void f() {
        X(false);
        this.w.g0();
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View h42Var;
        Context context = this.s;
        if (i != 0) {
            if (i != 1) {
                h42Var = new View(context);
                h42Var.setTag(-33024);
            } else {
                h42Var = new View(context);
                h42Var.setLayoutParams(new wf9(-1, nm.M(56.0f)));
                h42Var.setTag(-33024);
            }
        } else {
            h42Var = new h42(context, this.w.c);
        }
        return new kg9(h42Var);
    }
}
