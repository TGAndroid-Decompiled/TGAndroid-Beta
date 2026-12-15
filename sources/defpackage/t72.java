package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
public final class t72 {
    public long i;
    public p72 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public vub u;
    public long v;
    public final aa7 x;
    public final z97 y;
    public final u72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final f73 j = f73.j;
    public final int l = bm.M(4.0f);
    public final int m = bm.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public t72(u72 u72Var) {
        Drawable drawable;
        this.z = u72Var;
        ayb aybVar = u72Var.Q.J;
        if (aybVar != null) {
            drawable = aybVar.getDrawable("drawableMsgOutMedia");
        } else {
            drawable = null;
        }
        this.x = (aa7) (drawable == null ? eyb.P0("drawableMsgOutMedia") : drawable);
        this.y = new z97();
    }

    public final float a() {
        v72 v72Var = this.z.Q;
        float e0 = v72.e0(v72Var);
        float f = this.g;
        float f2 = this.e;
        float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.c)) / 200.0f);
        return v72Var.getPreviewScale() * bm.U1(f, f2, this.j.getInterpolation(min)) * e0;
    }

    public final void b(p72 p72Var, boolean z) {
        long j;
        ArrayList arrayList;
        this.k = p72Var;
        if (p72Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) p72Var.g;
        p72Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = elapsedRealtime - this.c;
        long j3 = 200;
        if (j2 < 200) {
            float f = ((float) j2) / 200.0f;
            this.g = bm.U1(this.g, this.e, f);
            this.f = bm.U1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = p72Var.b / 1000.0f;
        this.e = p72Var.a;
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
            s72 s72Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            uu6 uu6Var = (uu6) arrayList2.get(i);
            ta7 ta7Var = (ta7) hashMap.get(uu6Var);
            long j4 = j3;
            int i2 = i;
            this.i = Math.max(this.i, uu6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                s72 s72Var2 = (s72) arrayList.get(i3);
                if (s72Var2.b == uu6Var) {
                    s72Var = s72Var2;
                    break;
                }
                i3++;
            }
            if (s72Var == null) {
                s72 s72Var3 = new s72(this);
                s72Var3.f(uu6Var);
                s72Var3.d(p72Var, ta7Var, z);
                arrayList.add(s72Var3);
            } else {
                s72Var.d(p72Var, ta7Var, z);
            }
            i = i2 + 1;
            j3 = j4;
        }
        long j5 = j3;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            s72 s72Var4 = (s72) arrayList.get(i4);
            if (!hashMap.containsKey(s72Var4.b)) {
                if (s72Var4.k <= 0.0f && s72Var4.h + j5 <= elapsedRealtime) {
                    cza czaVar = s72Var4.s;
                    if (czaVar != null) {
                        czaVar.b(s72Var4.O.z);
                        s72Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                } else {
                    s72Var4.d(null, null, z);
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
