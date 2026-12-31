package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class hxa {
    public final Runnable a;
    public gxa b;
    public gxa c;
    public gxa d;
    public int e;
    public float f;
    public final ArrayList g;
    public final gxa h;
    public final gxa i;
    public final float j;
    public final byte k;
    public int l;
    public final un m;
    public int n = -1;

    public hxa(Runnable runnable, ArrayList arrayList, gxa gxaVar, gxa gxaVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = gxaVar;
        this.i = gxaVar2;
        this.j = f;
        this.k = i;
        un unVar = new un(runnable, 300L, t43.h);
        this.m = unVar;
        unVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = gxaVar;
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

    public final gxa d(boolean z) {
        ArrayList arrayList;
        Object obj;
        if (z) {
            gxa gxaVar = this.i;
            if (gxaVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return gxaVar;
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
            if (i2 != this.n && ((gxa) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((gxa) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = pm.a;
        if (arrayList2.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size()));
        }
        int intValue = ((Integer) obj).intValue();
        this.n = intValue;
        return (gxa) arrayList.get(intValue);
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
        gxa gxaVar;
        gxa d;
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
        un unVar = this.m;
        unVar.g = j;
        if (i2 >= b) {
            z2 = true;
        } else {
            z2 = false;
        }
        float e = unVar.e(z2);
        if (b == 3) {
            f2 = 0.75f;
        } else {
            f2 = 2.0f;
        }
        float V1 = (f * pm.V1(f2, 7.5f, e) * this.j) + this.f;
        this.f = V1;
        int i3 = (V1 > 0.0f ? 1 : (V1 == 0.0f ? 0 : -1));
        gxa gxaVar2 = this.i;
        if (i3 >= 0) {
            double d2 = V1;
            if (Math.floor(d2) + 1.0d > this.e && (gxaVar = this.c) != gxaVar2) {
                this.b = gxaVar;
                gxa gxaVar3 = this.d;
                this.c = gxaVar3;
                if (gxaVar3 == gxaVar2) {
                    d = null;
                } else {
                    d = d(z);
                }
                this.d = d;
                this.e = ((int) Math.floor(d2)) + 1;
            }
        }
        if (this.c == gxaVar2) {
            return Math.min(V1, this.e + 0.5f);
        }
        return V1;
    }
}
