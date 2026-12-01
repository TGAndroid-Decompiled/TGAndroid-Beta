package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class ec6 implements ib9, mhc {
    public final k98 a;

    public ec6(k98 k98Var) {
        this.a = k98Var;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        k98 k98Var = this.a;
        eu euVar = k98Var.c;
        ArrayList arrayList = k98Var.r;
        uc6 uc6Var = ((sc6) view).f;
        int i5 = k98Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= uc6Var.f.size()) {
                break;
            }
            tc6 tc6Var = (tc6) uc6Var.f.get(i7);
            long j2 = tc6Var.g;
            if (j2 > 0 && currentTime - tc6Var.d <= ej5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(tc6Var.a));
            }
            i7++;
        }
        dd6 dd6Var = k98Var.Q;
        if (dd6Var != null) {
            j = dd6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                tc6 tc6Var2 = (tc6) arrayList.get(i8);
                if (tc6Var2.b || !tc6Var2.e || tc6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(tc6Var2.a)) || (k98Var.x == uc6Var.b && (i4 = k98Var.y) != 0 && tc6Var2.a >= i4)) {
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
                tc6 tc6Var3 = (tc6) arrayList.get(i6);
                if (tc6Var3.b || !tc6Var3.e || tc6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(tc6Var3.a))) {
                        i2 = tc6Var3.a;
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
        k98Var.x = uc6Var.b;
        k98Var.y = i2;
        k98Var.E = true;
        gc9 itemAnimator = euVar.getItemAnimator();
        euVar.setItemAnimator(null);
        k98Var.d.h1(i9, euVar.getHeight() / 2, true);
        k98Var.e.g(i9);
        euVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
