package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class nf6 implements pf9, kmc {
    public final pd8 a;

    public nf6(pd8 pd8Var) {
        this.a = pd8Var;
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        pd8 pd8Var = this.a;
        cv cvVar = pd8Var.c;
        ArrayList arrayList = pd8Var.r;
        eg6 eg6Var = ((cg6) view).f;
        int i5 = pd8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= eg6Var.f.size()) {
                break;
            }
            dg6 dg6Var = (dg6) eg6Var.f.get(i7);
            long j2 = dg6Var.g;
            if (j2 > 0 && currentTime - dg6Var.d <= lm5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(dg6Var.a));
            }
            i7++;
        }
        ng6 ng6Var = pd8Var.Q;
        if (ng6Var != null) {
            j = ng6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                dg6 dg6Var2 = (dg6) arrayList.get(i8);
                if (dg6Var2.b || !dg6Var2.e || dg6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(dg6Var2.a)) || (pd8Var.x == eg6Var.b && (i4 = pd8Var.y) != 0 && dg6Var2.a >= i4)) {
                        i9++;
                    }
                }
                i8++;
            } else {
                i3 = -1;
                break;
            }
        }
        if (i3 < 0) {
            int i10 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                dg6 dg6Var3 = (dg6) arrayList.get(i6);
                if (dg6Var3.b || !dg6Var3.e || dg6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(dg6Var3.a))) {
                        i2 = dg6Var3.a;
                        break;
                    }
                    i10++;
                }
                i6++;
            }
            i9 = i10;
        } else {
            i2 = i3;
        }
        if (i2 < 0) {
            return;
        }
        pd8Var.x = eg6Var.b;
        pd8Var.y = i2;
        pd8Var.E = true;
        kg9 itemAnimator = cvVar.getItemAnimator();
        cvVar.setItemAnimator(null);
        pd8Var.d.h1(i9, cvVar.getHeight() / 2, true);
        pd8Var.e.g(i9);
        cvVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
