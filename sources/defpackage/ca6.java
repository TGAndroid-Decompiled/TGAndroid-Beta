package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class ca6 implements a99, afc {
    public final a78 a;

    public ca6(a78 a78Var) {
        this.a = a78Var;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        a78 a78Var = this.a;
        fu fuVar = a78Var.c;
        ArrayList arrayList = a78Var.r;
        ra6 ra6Var = ((pa6) view).f;
        int i5 = a78Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= ra6Var.f.size()) {
                break;
            }
            qa6 qa6Var = (qa6) ra6Var.f.get(i7);
            long j2 = qa6Var.g;
            if (j2 > 0 && currentTime - qa6Var.d <= ch5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(qa6Var.a));
            }
            i7++;
        }
        ab6 ab6Var = a78Var.Q;
        if (ab6Var != null) {
            j = ab6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                qa6 qa6Var2 = (qa6) arrayList.get(i8);
                if (qa6Var2.b || !qa6Var2.e || qa6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(qa6Var2.a)) || (a78Var.x == ra6Var.b && (i4 = a78Var.y) != 0 && qa6Var2.a >= i4)) {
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
                qa6 qa6Var3 = (qa6) arrayList.get(i6);
                if (qa6Var3.b || !qa6Var3.e || qa6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(qa6Var3.a))) {
                        i2 = qa6Var3.a;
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
        a78Var.x = ra6Var.b;
        a78Var.y = i2;
        a78Var.E = true;
        w99 itemAnimator = fuVar.getItemAnimator();
        fuVar.setItemAnimator(null);
        a78Var.d.h1(i9, fuVar.getHeight() / 2, true);
        a78Var.e.g(i9);
        fuVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
