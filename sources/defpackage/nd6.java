package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class nd6 implements rd9, gkc {
    public final rb8 a;

    public nd6(rb8 rb8Var) {
        this.a = rb8Var;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        rb8 rb8Var = this.a;
        xu xuVar = rb8Var.c;
        ArrayList arrayList = rb8Var.r;
        ee6 ee6Var = ((ce6) view).f;
        int i5 = rb8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= ee6Var.f.size()) {
                break;
            }
            de6 de6Var = (de6) ee6Var.f.get(i7);
            long j2 = de6Var.g;
            if (j2 > 0 && currentTime - de6Var.d <= nk5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(de6Var.a));
            }
            i7++;
        }
        ne6 ne6Var = rb8Var.Q;
        if (ne6Var != null) {
            j = ne6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                de6 de6Var2 = (de6) arrayList.get(i8);
                if (de6Var2.b || !de6Var2.e || de6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(de6Var2.a)) || (rb8Var.x == ee6Var.b && (i4 = rb8Var.y) != 0 && de6Var2.a >= i4)) {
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
                de6 de6Var3 = (de6) arrayList.get(i6);
                if (de6Var3.b || !de6Var3.e || de6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(de6Var3.a))) {
                        i2 = de6Var3.a;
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
        rb8Var.x = ee6Var.b;
        rb8Var.y = i2;
        rb8Var.E = true;
        ne9 itemAnimator = xuVar.getItemAnimator();
        xuVar.setItemAnimator(null);
        rb8Var.d.h1(i9, xuVar.getHeight() / 2, true);
        rb8Var.e.g(i9);
        xuVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
