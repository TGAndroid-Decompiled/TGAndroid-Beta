package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class tf6 implements ze9, x7f {
    public final qd8 a;

    public tf6(qd8 qd8Var) {
        this.a = qd8Var;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        qd8 qd8Var = this.a;
        ov ovVar = qd8Var.c;
        ArrayList arrayList = qd8Var.r;
        jg6 jg6Var = ((hg6) view).f;
        int i5 = qd8Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= jg6Var.f.size()) {
                break;
            }
            ig6 ig6Var = (ig6) jg6Var.f.get(i7);
            long j2 = ig6Var.g;
            if (j2 > 0 && currentTime - ig6Var.d <= rm5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(ig6Var.a));
            }
            i7++;
        }
        sg6 sg6Var = qd8Var.T;
        if (sg6Var != null) {
            j = sg6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                ig6 ig6Var2 = (ig6) arrayList.get(i8);
                if (ig6Var2.b || !ig6Var2.e || ig6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(ig6Var2.a)) || (qd8Var.x == jg6Var.b && (i4 = qd8Var.y) != 0 && ig6Var2.a >= i4)) {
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
                ig6 ig6Var3 = (ig6) arrayList.get(i6);
                if (ig6Var3.b || !ig6Var3.e || ig6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(ig6Var3.a))) {
                        i2 = ig6Var3.a;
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
        qd8Var.x = jg6Var.b;
        qd8Var.y = i2;
        qd8Var.H = true;
        tf9 itemAnimator = ovVar.getItemAnimator();
        ovVar.setItemAnimator(null);
        qd8Var.d.h1(i9, ovVar.getHeight() / 2, true);
        qd8Var.e.g(i9);
        ovVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
