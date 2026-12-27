package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
public final class m92 {
    public long i;
    public i92 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public eod u;
    public long v;
    public final vg7 x;
    public final ug7 y;
    public final n92 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final d93 j = d93.j;
    public final int l = an.M(4.0f);
    public final int m = an.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public m92(n92 n92Var) {
        Drawable drawable;
        this.z = n92Var;
        krd krdVar = n92Var.T.M;
        if (krdVar != null) {
            drawable = krdVar.getDrawable("drawableMsgOutMedia");
        } else {
            drawable = null;
        }
        this.x = (vg7) (drawable == null ? ord.R0("drawableMsgOutMedia") : drawable);
        this.y = new ug7();
    }

    public final float a() {
        o92 o92Var = this.z.T;
        float d0 = o92.d0(o92Var);
        float f = this.g;
        float f2 = this.e;
        float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.c)) / 200.0f);
        return o92Var.getPreviewScale() * an.V1(f, f2, this.j.getInterpolation(min)) * d0;
    }

    public final void b(i92 i92Var, boolean z) {
        long j;
        ArrayList arrayList;
        this.k = i92Var;
        if (i92Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) i92Var.g;
        i92Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = elapsedRealtime - this.c;
        long j3 = 200;
        if (j2 < 200) {
            float f = ((float) j2) / 200.0f;
            this.g = an.V1(this.g, this.e, f);
            this.f = an.V1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = i92Var.b / 1000.0f;
        this.e = i92Var.a;
        if (z) {
            j = elapsedRealtime;
        } else {
            j = 0;
        }
        this.c = j;
        this.i = 0L;
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            l92 l92Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            t17 t17Var = (t17) arrayList2.get(i);
            nh7 nh7Var = (nh7) hashMap.get(t17Var);
            long j4 = j3;
            int i2 = i;
            this.i = Math.max(this.i, t17Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                l92 l92Var2 = (l92) arrayList.get(i3);
                if (l92Var2.b == t17Var) {
                    l92Var = l92Var2;
                    break;
                }
                i3++;
            }
            if (l92Var == null) {
                l92 l92Var3 = new l92(this);
                l92Var3.f(t17Var);
                l92Var3.d(i92Var, nh7Var, z);
                arrayList.add(l92Var3);
            } else {
                l92Var.d(i92Var, nh7Var, z);
            }
            i = i2 + 1;
            j3 = j4;
        }
        long j5 = j3;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            l92 l92Var4 = (l92) arrayList.get(i4);
            if (!hashMap.containsKey(l92Var4.b)) {
                if (l92Var4.k <= 0.0f && l92Var4.h + j5 <= elapsedRealtime) {
                    q8b q8bVar = l92Var4.s;
                    if (q8bVar != null) {
                        q8bVar.b(l92Var4.O.z);
                        l92Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                } else {
                    l92Var4.d(null, null, z);
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
