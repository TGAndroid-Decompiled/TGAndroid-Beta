package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class u1b {
    public final Runnable a;
    public t1b b;
    public t1b c;
    public t1b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final t1b h;
    public final t1b i;
    public final float j;
    public final byte k;
    public int l;
    public final zm m;
    public int n = -1;

    public u1b(Runnable runnable, ArrayList arrayList, t1b t1bVar, t1b t1bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = t1bVar;
        this.i = t1bVar2;
        this.j = f;
        this.k = i;
        zm zmVar = new zm(runnable, 300L, n63.h);
        this.m = zmVar;
        zmVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = t1bVar;
        this.c = d(false);
        this.d = d(false);
    }

    public final void a() {
        this.h.a();
        this.i.a();
    }

    public final boolean b(float f) {
        if (this.c == this.i && this.f + f >= this.e + 0.5f) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        if (this.c == this.i && this.f >= this.e + 0.5f) {
            return true;
        }
        return false;
    }

    public final t1b d(boolean z) {
        ArrayList arrayList;
        Object obj;
        if (z) {
            t1b t1bVar = this.i;
            if (t1bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return t1bVar;
                }
                this.l = i - 1;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList = this.g;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (i2 != this.n && ((t1b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((t1b) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = ul.a;
        if (arrayList2.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size()));
        }
        int intValue = ((Integer) obj).intValue();
        this.n = intValue;
        return (t1b) arrayList.get(intValue);
    }

    public final void e() {
        this.b = this.c;
        this.c = this.i;
        this.d = null;
        int i = this.e + 1;
        this.e = i;
        this.f = i + 0.5f;
    }

    public final float f(boolean z, float f) {
        int i;
        long j;
        boolean z2;
        float f2;
        t1b t1bVar;
        t1b d;
        int i2 = this.l;
        byte b = this.k;
        if (i2 >= b) {
            j = 450;
        } else {
            if (b == 3) {
                i = 4500;
            } else {
                i = 2500;
            }
            j = i;
        }
        zm zmVar = this.m;
        zmVar.g = j;
        if (i2 >= b) {
            z2 = true;
        } else {
            z2 = false;
        }
        float d2 = zmVar.d(z2);
        if (b == 3) {
            f2 = 0.75f;
        } else {
            f2 = 2.0f;
        }
        float T1 = (f * ul.T1(f2, 7.5f, d2) * this.j) + this.f;
        this.f = T1;
        int i3 = (T1 > 0.0f ? 1 : (T1 == 0.0f ? 0 : -1));
        t1b t1bVar2 = this.i;
        if (i3 >= 0) {
            double d3 = T1;
            if (Math.floor(d3) + 1.0d > this.e && (t1bVar = this.c) != t1bVar2) {
                this.b = t1bVar;
                t1b t1bVar3 = this.d;
                this.c = t1bVar3;
                if (t1bVar3 == t1bVar2) {
                    d = null;
                } else {
                    d = d(z);
                }
                this.d = d;
                this.e = ((int) Math.floor(d3)) + 1;
            }
        }
        if (this.c == t1bVar2) {
            return Math.min(T1, this.e + 0.5f);
        }
        return T1;
    }
}
