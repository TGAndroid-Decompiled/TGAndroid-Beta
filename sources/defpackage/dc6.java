package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class dc6 implements fb9, jhc {
    public final h98 a;

    public dc6(h98 h98Var) {
        this.a = h98Var;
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
        h98 h98Var = this.a;
        eu euVar = h98Var.c;
        ArrayList arrayList = h98Var.r;
        tc6 tc6Var = ((rc6) view).f;
        int i5 = h98Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= tc6Var.f.size()) {
                break;
            }
            sc6 sc6Var = (sc6) tc6Var.f.get(i7);
            long j2 = sc6Var.g;
            if (j2 > 0 && currentTime - sc6Var.d <= dj5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(sc6Var.a));
            }
            i7++;
        }
        cd6 cd6Var = h98Var.Q;
        if (cd6Var != null) {
            j = cd6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                sc6 sc6Var2 = (sc6) arrayList.get(i8);
                if (sc6Var2.b || !sc6Var2.e || sc6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(sc6Var2.a)) || (h98Var.x == tc6Var.b && (i4 = h98Var.y) != 0 && sc6Var2.a >= i4)) {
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
                sc6 sc6Var3 = (sc6) arrayList.get(i6);
                if (sc6Var3.b || !sc6Var3.e || sc6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(sc6Var3.a))) {
                        i2 = sc6Var3.a;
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
        h98Var.x = tc6Var.b;
        h98Var.y = i2;
        h98Var.E = true;
        dc9 itemAnimator = euVar.getItemAnimator();
        euVar.setItemAnimator(null);
        h98Var.d.h1(i9, euVar.getHeight() / 2, true);
        h98Var.e.g(i9);
        euVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
