package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class c4b {
    public final Runnable a;
    public b4b b;
    public b4b c;
    public b4b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final b4b h;
    public final b4b i;
    public final float j;
    public final byte k;
    public int l;
    public final gn m;
    public int n = -1;

    public c4b(Runnable runnable, ArrayList arrayList, b4b b4bVar, b4b b4bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = b4bVar;
        this.i = b4bVar2;
        this.j = f;
        this.k = i;
        gn gnVar = new gn(runnable, 300L, f73.h);
        this.m = gnVar;
        gnVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = b4bVar;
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

    public final b4b d(boolean z) {
        ArrayList arrayList;
        Object obj;
        if (z) {
            b4b b4bVar = this.i;
            if (b4bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return b4bVar;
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
            if (i2 != this.n && ((b4b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((b4b) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = bm.a;
        if (arrayList2.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size()));
        }
        int intValue = ((Integer) obj).intValue();
        this.n = intValue;
        return (b4b) arrayList.get(intValue);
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
        b4b b4bVar;
        b4b d;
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
        gn gnVar = this.m;
        gnVar.g = j;
        if (i2 >= b) {
            z2 = true;
        } else {
            z2 = false;
        }
        float d2 = gnVar.d(z2);
        if (b == 3) {
            f2 = 0.75f;
        } else {
            f2 = 2.0f;
        }
        float U1 = (f * bm.U1(f2, 7.5f, d2) * this.j) + this.f;
        this.f = U1;
        int i3 = (U1 > 0.0f ? 1 : (U1 == 0.0f ? 0 : -1));
        b4b b4bVar2 = this.i;
        if (i3 >= 0) {
            double d3 = U1;
            if (Math.floor(d3) + 1.0d > this.e && (b4bVar = this.c) != b4bVar2) {
                this.b = b4bVar;
                b4b b4bVar3 = this.d;
                this.c = b4bVar3;
                if (b4bVar3 == b4bVar2) {
                    d = null;
                } else {
                    d = d(z);
                }
                this.d = d;
                this.e = ((int) Math.floor(d3)) + 1;
            }
        }
        if (this.c == b4bVar2) {
            return Math.min(U1, this.e + 0.5f);
        }
        return U1;
    }
}
