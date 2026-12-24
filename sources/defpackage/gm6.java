package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class gm6 implements jo9, eyc {
    public final yl8 a;

    public gm6(yl8 yl8Var) {
        this.a = yl8Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        yl8 yl8Var = this.a;
        ew ewVar = yl8Var.c;
        ArrayList arrayList = yl8Var.r;
        wm6 wm6Var = ((um6) view).f;
        int i5 = yl8Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= wm6Var.f.size()) {
                break;
            }
            vm6 vm6Var = (vm6) wm6Var.f.get(i7);
            long j2 = vm6Var.g;
            if (j2 > 0 && currentTime - vm6Var.d <= ps5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(vm6Var.a));
            }
            i7++;
        }
        fn6 fn6Var = yl8Var.T;
        if (fn6Var != null) {
            j = fn6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                vm6 vm6Var2 = (vm6) arrayList.get(i8);
                if (vm6Var2.b || !vm6Var2.e || vm6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(vm6Var2.a)) || (yl8Var.x == wm6Var.b && (i4 = yl8Var.y) != 0 && vm6Var2.a >= i4)) {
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
                vm6 vm6Var3 = (vm6) arrayList.get(i6);
                if (vm6Var3.b || !vm6Var3.e || vm6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(vm6Var3.a))) {
                        i2 = vm6Var3.a;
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
        yl8Var.x = wm6Var.b;
        yl8Var.y = i2;
        yl8Var.H = true;
        ep9 itemAnimator = ewVar.getItemAnimator();
        ewVar.setItemAnimator(null);
        yl8Var.d.h1(i9, ewVar.getHeight() / 2, true);
        yl8Var.e.g(i9);
        ewVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
