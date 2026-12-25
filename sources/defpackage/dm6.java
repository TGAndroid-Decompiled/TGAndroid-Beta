package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class dm6 implements jn9, wwc {
    public final yk8 a;

    public dm6(yk8 yk8Var) {
        this.a = yk8Var;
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
        yk8 yk8Var = this.a;
        ew ewVar = yk8Var.c;
        ArrayList arrayList = yk8Var.r;
        tm6 tm6Var = ((rm6) view).f;
        int i5 = yk8Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= tm6Var.f.size()) {
                break;
            }
            sm6 sm6Var = (sm6) tm6Var.f.get(i7);
            long j2 = sm6Var.g;
            if (j2 > 0 && currentTime - sm6Var.d <= ls5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(sm6Var.a));
            }
            i7++;
        }
        cn6 cn6Var = yk8Var.T;
        if (cn6Var != null) {
            j = cn6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                sm6 sm6Var2 = (sm6) arrayList.get(i8);
                if (sm6Var2.b || !sm6Var2.e || sm6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(sm6Var2.a)) || (yk8Var.x == tm6Var.b && (i4 = yk8Var.y) != 0 && sm6Var2.a >= i4)) {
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
                sm6 sm6Var3 = (sm6) arrayList.get(i6);
                if (sm6Var3.b || !sm6Var3.e || sm6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(sm6Var3.a))) {
                        i2 = sm6Var3.a;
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
        yk8Var.x = tm6Var.b;
        yk8Var.y = i2;
        yk8Var.H = true;
        eo9 itemAnimator = ewVar.getItemAnimator();
        ewVar.setItemAnimator(null);
        yk8Var.d.h1(i9, ewVar.getHeight() / 2, true);
        yk8Var.e.g(i9);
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
