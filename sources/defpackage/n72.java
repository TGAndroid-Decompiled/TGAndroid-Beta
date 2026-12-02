package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
public final class n72 {
    public long i;
    public j72 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public nqb u;
    public long v;
    public final s77 x;
    public final r77 y;
    public final o72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final j63 j = j63.j;
    public final int l = ol.M(4.0f);
    public final int m = ol.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public n72(o72 o72Var) {
        Drawable drawable;
        this.z = o72Var;
        stb stbVar = o72Var.Q.J;
        if (stbVar != null) {
            drawable = stbVar.getDrawable("drawableMsgOutMedia");
        } else {
            drawable = null;
        }
        this.x = (s77) (drawable == null ? xtb.P0("drawableMsgOutMedia") : drawable);
        this.y = new r77();
    }

    public final float a() {
        p72 p72Var = this.z.Q;
        float d0 = p72.d0(p72Var);
        float f = this.g;
        float f2 = this.e;
        float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.c)) / 200.0f);
        return p72Var.getPreviewScale() * ol.S1(f, f2, this.j.getInterpolation(min)) * d0;
    }

    public final void b(j72 j72Var, boolean z) {
        long j;
        ArrayList arrayList;
        this.k = j72Var;
        if (j72Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) j72Var.g;
        j72Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = elapsedRealtime - this.c;
        long j3 = 200;
        if (j2 < 200) {
            float f = ((float) j2) / 200.0f;
            this.g = ol.S1(this.g, this.e, f);
            this.f = ol.S1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = j72Var.b / 1000.0f;
        this.e = j72Var.a;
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
            m72 m72Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            ls6 ls6Var = (ls6) arrayList2.get(i);
            l87 l87Var = (l87) hashMap.get(ls6Var);
            long j4 = j3;
            int i2 = i;
            this.i = Math.max(this.i, ls6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                m72 m72Var2 = (m72) arrayList.get(i3);
                if (m72Var2.b == ls6Var) {
                    m72Var = m72Var2;
                    break;
                }
                i3++;
            }
            if (m72Var == null) {
                m72 m72Var3 = new m72(this);
                m72Var3.f(ls6Var);
                m72Var3.d(j72Var, l87Var, z);
                arrayList.add(m72Var3);
            } else {
                m72Var.d(j72Var, l87Var, z);
            }
            i = i2 + 1;
            j3 = j4;
        }
        long j5 = j3;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            m72 m72Var4 = (m72) arrayList.get(i4);
            if (!hashMap.containsKey(m72Var4.b)) {
                if (m72Var4.k <= 0.0f && m72Var4.h + j5 <= elapsedRealtime) {
                    eva evaVar = m72Var4.s;
                    if (evaVar != null) {
                        evaVar.b(m72Var4.O.z);
                        m72Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                } else {
                    m72Var4.d(null, null, z);
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
