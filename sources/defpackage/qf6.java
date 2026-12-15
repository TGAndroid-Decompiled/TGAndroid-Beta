package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class qf6 implements tf9, tmc {
    public final td8 a;

    public qf6(td8 td8Var) {
        this.a = td8Var;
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
        td8 td8Var = this.a;
        cv cvVar = td8Var.c;
        ArrayList arrayList = td8Var.r;
        hg6 hg6Var = ((fg6) view).f;
        int i5 = td8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= hg6Var.f.size()) {
                break;
            }
            gg6 gg6Var = (gg6) hg6Var.f.get(i7);
            long j2 = gg6Var.g;
            if (j2 > 0 && currentTime - gg6Var.d <= om5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(gg6Var.a));
            }
            i7++;
        }
        qg6 qg6Var = td8Var.Q;
        if (qg6Var != null) {
            j = qg6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                gg6 gg6Var2 = (gg6) arrayList.get(i8);
                if (gg6Var2.b || !gg6Var2.e || gg6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(gg6Var2.a)) || (td8Var.x == hg6Var.b && (i4 = td8Var.y) != 0 && gg6Var2.a >= i4)) {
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
                gg6 gg6Var3 = (gg6) arrayList.get(i6);
                if (gg6Var3.b || !gg6Var3.e || gg6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(gg6Var3.a))) {
                        i2 = gg6Var3.a;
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
        td8Var.x = hg6Var.b;
        td8Var.y = i2;
        td8Var.E = true;
        og9 itemAnimator = cvVar.getItemAnimator();
        cvVar.setItemAnimator(null);
        td8Var.d.h1(i9, cvVar.getHeight() / 2, true);
        td8Var.e.g(i9);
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
