package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class te6 implements we9, alc {
    public final wc8 a;

    public te6(wc8 wc8Var) {
        this.a = wc8Var;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        long j;
        int i2;
        int i3;
        int i4;
        wc8 wc8Var = this.a;
        cv cvVar = wc8Var.c;
        ArrayList arrayList = wc8Var.r;
        jf6 jf6Var = ((hf6) view).f;
        int i5 = wc8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 0;
            if (i7 >= jf6Var.f.size()) {
                break;
            }
            if6 if6Var = (if6) jf6Var.f.get(i7);
            long j2 = if6Var.g;
            if (j2 > 0 && currentTime - if6Var.d <= rl5.b(i5, (int) j2, 0)) {
                hashSet.add(Integer.valueOf(if6Var.a));
            }
            i7++;
        }
        sf6 sf6Var = wc8Var.Q;
        if (sf6Var != null) {
            j = sf6Var.m();
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 < arrayList.size()) {
                if6 if6Var2 = (if6) arrayList.get(i8);
                if (if6Var2.b || !if6Var2.e || if6Var2.g >= j) {
                    if (!hashSet.contains(Integer.valueOf(if6Var2.a)) || (wc8Var.x == jf6Var.b && (i4 = wc8Var.y) != 0 && if6Var2.a >= i4)) {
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
                if6 if6Var3 = (if6) arrayList.get(i6);
                if (if6Var3.b || !if6Var3.e || if6Var3.g >= j) {
                    if (hashSet.contains(Integer.valueOf(if6Var3.a))) {
                        i2 = if6Var3.a;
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
        wc8Var.x = jf6Var.b;
        wc8Var.y = i2;
        wc8Var.E = true;
        rf9 itemAnimator = cvVar.getItemAnimator();
        cvVar.setItemAnimator(null);
        wc8Var.d.h1(i9, cvVar.getHeight() / 2, true);
        wc8Var.e.g(i9);
        cvVar.setItemAnimator(itemAnimator);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Long l = (Long) num;
        return this.a.f((Long) obj);
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
