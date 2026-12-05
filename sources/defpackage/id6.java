package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class id6 implements id9, zjc {
    public final kb8 a;

    public id6(kb8 kb8Var) {
        this.a = kb8Var;
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        kb8 kb8Var = this.a;
        su suVar = kb8Var.c;
        ArrayList arrayList = kb8Var.r;
        zd6 zd6Var = ((xd6) view).f;
        int i5 = kb8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= zd6Var.f.size()) {
                break;
            }
            yd6 yd6Var = (yd6) zd6Var.f.get(i7);
            long j2 = yd6Var.g;
            if (j2 > 0 && currentTime - yd6Var.d <= hk5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(yd6Var.a));
            }
            i7++;
        }
        ie6 ie6Var = kb8Var.Q;
        if (ie6Var != null) {
            j = ie6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                yd6 yd6Var2 = (yd6) arrayList.get(i8);
                if (yd6Var2.b || !yd6Var2.e || yd6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(yd6Var2.a)) || (kb8Var.x == zd6Var.b && (i4 = kb8Var.y) != 0 && yd6Var2.a >= i4)) {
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
                yd6 yd6Var3 = (yd6) arrayList.get(i6);
                if (yd6Var3.b || !yd6Var3.e || yd6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(yd6Var3.a))) {
                        i2 = yd6Var3.a;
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
        kb8Var.x = zd6Var.b;
        kb8Var.y = i2;
        kb8Var.E = true;
        de9 itemAnimator = suVar.getItemAnimator();
        suVar.setItemAnimator(null);
        kb8Var.d.h1(i9, suVar.getHeight() / 2, true);
        kb8Var.e.g(i9);
        suVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
