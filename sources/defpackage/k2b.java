package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class k2b {
    public final Runnable a;
    public j2b b;
    public j2b c;
    public j2b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final j2b h;
    public final j2b i;
    public final float j;
    public final byte k;
    public int l;
    public final fn m;
    public int n = -1;

    public k2b(Runnable runnable, ArrayList arrayList, j2b j2bVar, j2b j2bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = j2bVar;
        this.i = j2bVar2;
        this.j = f;
        this.k = i;
        fn fnVar = new fn(runnable, 300L, r63.h);
        this.m = fnVar;
        fnVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = j2bVar;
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

    public final j2b d(boolean z) {
        ArrayList arrayList;
        Object obj;
        if (z) {
            j2b j2bVar = this.i;
            if (j2bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return j2bVar;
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
            if (i2 != this.n && ((j2b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((j2b) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = am.a;
        if (arrayList2.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size()));
        }
        int intValue = ((Integer) obj).intValue();
        this.n = intValue;
        return (j2b) arrayList.get(intValue);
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
        j2b j2bVar;
        j2b d;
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
        fn fnVar = this.m;
        fnVar.g = j;
        if (i2 >= b) {
            z2 = true;
        } else {
            z2 = false;
        }
        float d2 = fnVar.d(z2);
        if (b == 3) {
            f2 = 0.75f;
        } else {
            f2 = 2.0f;
        }
        float U1 = (f * am.U1(f2, 7.5f, d2) * this.j) + this.f;
        this.f = U1;
        int i3 = (U1 > 0.0f ? 1 : (U1 == 0.0f ? 0 : -1));
        j2b j2bVar2 = this.i;
        if (i3 >= 0) {
            double d3 = U1;
            if (Math.floor(d3) + 1.0d > this.e && (j2bVar = this.c) != j2bVar2) {
                this.b = j2bVar;
                j2b j2bVar3 = this.d;
                this.c = j2bVar3;
                if (j2bVar3 == j2bVar2) {
                    d = null;
                } else {
                    d = d(z);
                }
                this.d = d;
                this.e = ((int) Math.floor(d3)) + 1;
            }
        }
        if (this.c == j2bVar2) {
            return Math.min(U1, this.e + 0.5f);
        }
        return U1;
    }
}
