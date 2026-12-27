package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class odb {
    public final Runnable a;
    public ndb b;
    public ndb c;
    public ndb d;
    public int e;
    public float f;
    public final ArrayList g;
    public final ndb h;
    public final ndb i;
    public final float j;
    public final byte k;
    public int l;
    public final go m;
    public int n = -1;

    public odb(Runnable runnable, ArrayList arrayList, ndb ndbVar, ndb ndbVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = ndbVar;
        this.i = ndbVar2;
        this.j = f;
        this.k = i;
        go goVar = new go(runnable, 300L, d93.h);
        this.m = goVar;
        goVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = ndbVar;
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

    public final ndb d(boolean z) {
        ArrayList arrayList;
        Object obj;
        if (z) {
            ndb ndbVar = this.i;
            if (ndbVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return ndbVar;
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
            if (i2 != this.n && ((ndb) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((ndb) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = an.a;
        if (arrayList2.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size()));
        }
        int intValue = ((Integer) obj).intValue();
        this.n = intValue;
        return (ndb) arrayList.get(intValue);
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
        ndb ndbVar;
        ndb d;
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
        go goVar = this.m;
        goVar.g = j;
        if (i2 >= b) {
            z2 = true;
        } else {
            z2 = false;
        }
        float e = goVar.e(z2);
        if (b == 3) {
            f2 = 0.75f;
        } else {
            f2 = 2.0f;
        }
        float V1 = (f * an.V1(f2, 7.5f, e) * this.j) + this.f;
        this.f = V1;
        int i3 = (V1 > 0.0f ? 1 : (V1 == 0.0f ? 0 : -1));
        ndb ndbVar2 = this.i;
        if (i3 >= 0) {
            double d2 = V1;
            if (Math.floor(d2) + 1.0d > this.e && (ndbVar = this.c) != ndbVar2) {
                this.b = ndbVar;
                ndb ndbVar3 = this.d;
                this.c = ndbVar3;
                if (ndbVar3 == ndbVar2) {
                    d = null;
                } else {
                    d = d(z);
                }
                this.d = d;
                this.e = ((int) Math.floor(d2)) + 1;
            }
        }
        if (this.c == ndbVar2) {
            return Math.min(V1, this.e + 0.5f);
        }
        return V1;
    }
}
