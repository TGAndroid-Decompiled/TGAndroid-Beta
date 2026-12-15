package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class sf6 implements vf9, wmc {
    public final vd8 a;

    public sf6(vd8 vd8Var) {
        this.a = vd8Var;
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
        vd8 vd8Var = this.a;
        cv cvVar = vd8Var.c;
        ArrayList arrayList = vd8Var.r;
        jg6 jg6Var = ((hg6) view).f;
        int i5 = vd8Var.O;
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
            if (j2 > 0 && currentTime - ig6Var.d <= qm5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(ig6Var.a));
            }
            i7++;
        }
        sg6 sg6Var = vd8Var.Q;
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
                    if (!hashSet.contains(Integer.valueOf(ig6Var2.a)) || (vd8Var.x == jg6Var.b && (i4 = vd8Var.y) != 0 && ig6Var2.a >= i4)) {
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
        vd8Var.x = jg6Var.b;
        vd8Var.y = i2;
        vd8Var.E = true;
        qg9 itemAnimator = cvVar.getItemAnimator();
        cvVar.setItemAnimator(null);
        vd8Var.d.h1(i9, cvVar.getHeight() / 2, true);
        vd8Var.e.g(i9);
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
