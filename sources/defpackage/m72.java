package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
public final class m72 {
    public long i;
    public i72 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public qfe u;
    public long v;
    public final x97 x;
    public final w97 y;
    public final n72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final h63 j = h63.j;
    public final int l = nm.M(4.0f);
    public final int m = nm.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public m72(n72 n72Var) {
        Drawable drawable;
        this.z = n72Var;
        wie wieVar = n72Var.T.M;
        if (wieVar != null) {
            drawable = wieVar.getDrawable("drawableMsgOutMedia");
        } else {
            drawable = null;
        }
        this.x = (x97) (drawable == null ? aje.R0("drawableMsgOutMedia") : drawable);
        this.y = new w97();
    }

    public final float a() {
        o72 o72Var = this.z.T;
        float e0 = o72.e0(o72Var);
        float f = this.g;
        float f2 = this.e;
        float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.c)) / 200.0f);
        return o72Var.getPreviewScale() * nm.V1(f, f2, this.j.getInterpolation(min)) * e0;
    }

    public final void b(i72 i72Var, boolean z) {
        long j;
        ArrayList arrayList;
        this.k = i72Var;
        if (i72Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) i72Var.g;
        i72Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = elapsedRealtime - this.c;
        long j3 = 200;
        if (j2 < 200) {
            float f = ((float) j2) / 200.0f;
            this.g = nm.V1(this.g, this.e, f);
            this.f = nm.V1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = i72Var.b / 1000.0f;
        this.e = i72Var.a;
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
            l72 l72Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            uu6 uu6Var = (uu6) arrayList2.get(i);
            oa7 oa7Var = (oa7) hashMap.get(uu6Var);
            long j4 = j3;
            int i2 = i;
            this.i = Math.max(this.i, uu6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                l72 l72Var2 = (l72) arrayList.get(i3);
                if (l72Var2.b == uu6Var) {
                    l72Var = l72Var2;
                    break;
                }
                i3++;
            }
            if (l72Var == null) {
                l72 l72Var3 = new l72(this);
                l72Var3.f(uu6Var);
                l72Var3.d(i72Var, oa7Var, z);
                arrayList.add(l72Var3);
            } else {
                l72Var.d(i72Var, oa7Var, z);
            }
            i = i2 + 1;
            j3 = j4;
        }
        long j5 = j3;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            l72 l72Var4 = (l72) arrayList.get(i4);
            if (!hashMap.containsKey(l72Var4.b)) {
                if (l72Var4.k <= 0.0f && l72Var4.h + j5 <= elapsedRealtime) {
                    oxa oxaVar = l72Var4.s;
                    if (oxaVar != null) {
                        oxaVar.b(l72Var4.O.z);
                        l72Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                } else {
                    l72Var4.d(null, null, z);
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
