package defpackage;

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class vcb {
    public final Runnable a;
    public ucb b;
    public ucb c;
    public ucb d;
    public int e;
    public float f;
    public final ArrayList g;
    public final ucb h;
    public final ucb i;
    public final float j;
    public final byte k;
    public int l;
    public final io m;
    public int n = -1;

    public vcb(Runnable runnable, ArrayList arrayList, ucb ucbVar, ucb ucbVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = ucbVar;
        this.i = ucbVar2;
        this.j = f;
        this.k = i;
        io ioVar = new io(runnable, 300L, k93.h);
        this.m = ioVar;
        ioVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = ucbVar;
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

    public final ucb d(boolean z) {
        ArrayList arrayList;
        Object obj;
        if (z) {
            ucb ucbVar = this.i;
            if (ucbVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return ucbVar;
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
            if (i2 != this.n && ((ucb) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((ucb) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = cn.a;
        if (arrayList2.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size()));
        }
        int intValue = ((Integer) obj).intValue();
        this.n = intValue;
        return (ucb) arrayList.get(intValue);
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
        ucb ucbVar;
        ucb d;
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
        io ioVar = this.m;
        ioVar.g = j;
        if (i2 >= b) {
            z2 = true;
        } else {
            z2 = false;
        }
        float e = ioVar.e(z2);
        if (b == 3) {
            f2 = 0.75f;
        } else {
            f2 = 2.0f;
        }
        float V1 = (f * cn.V1(f2, 7.5f, e) * this.j) + this.f;
        this.f = V1;
        int i3 = (V1 > 0.0f ? 1 : (V1 == 0.0f ? 0 : -1));
        ucb ucbVar2 = this.i;
        if (i3 >= 0) {
            double d2 = V1;
            if (Math.floor(d2) + 1.0d > this.e && (ucbVar = this.c) != ucbVar2) {
                this.b = ucbVar;
                ucb ucbVar3 = this.d;
                this.c = ucbVar3;
                if (ucbVar3 == ucbVar2) {
                    d = null;
                } else {
                    d = d(z);
                }
                this.d = d;
                this.e = ((int) Math.floor(d2)) + 1;
            }
        }
        if (this.c == ucbVar2) {
            return Math.min(V1, this.e + 0.5f);
        }
        return V1;
    }
}
