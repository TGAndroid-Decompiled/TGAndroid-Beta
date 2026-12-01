package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class bza {
    public final Runnable a;
    public aza b;
    public aza c;
    public aza d;
    public int e;
    public float f;
    public final ArrayList g;
    public final aza h;
    public final aza i;
    public final float j;
    public final byte k;
    public int l;
    public final lm m;
    public int n = -1;

    public bza(Runnable runnable, ArrayList arrayList, aza azaVar, aza azaVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = azaVar;
        this.i = azaVar2;
        this.j = f;
        this.k = i;
        lm lmVar = new lm(runnable, 300L, q53.h);
        this.m = lmVar;
        lmVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = azaVar;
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

    public final aza d(boolean z) {
        ArrayList arrayList;
        Object obj;
        if (z) {
            aza azaVar = this.i;
            if (azaVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return azaVar;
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
            if (i2 != this.n && ((aza) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((aza) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = gl.a;
        if (arrayList2.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size()));
        }
        int intValue = ((Integer) obj).intValue();
        this.n = intValue;
        return (aza) arrayList.get(intValue);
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
        aza azaVar;
        aza d;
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
        lm lmVar = this.m;
        lmVar.g = j;
        if (i2 >= b) {
            z2 = true;
        } else {
            z2 = false;
        }
        float d2 = lmVar.d(z2);
        if (b == 3) {
            f2 = 0.75f;
        } else {
            f2 = 2.0f;
        }
        float S1 = (f * gl.S1(f2, 7.5f, d2) * this.j) + this.f;
        this.f = S1;
        int i3 = (S1 > 0.0f ? 1 : (S1 == 0.0f ? 0 : -1));
        aza azaVar2 = this.i;
        if (i3 >= 0) {
            double d3 = S1;
            if (Math.floor(d3) + 1.0d > this.e && (azaVar = this.c) != azaVar2) {
                this.b = azaVar;
                aza azaVar3 = this.d;
                this.c = azaVar3;
                if (azaVar3 == azaVar2) {
                    d = null;
                } else {
                    d = d(z);
                }
                this.d = d;
                this.e = ((int) Math.floor(d3)) + 1;
            }
        }
        if (this.c == azaVar2) {
            return Math.min(S1, this.e + 0.5f);
        }
        return S1;
    }
}
