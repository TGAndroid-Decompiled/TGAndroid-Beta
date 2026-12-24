package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
public final class t92 {
    public long i;
    public p92 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public z4c u;
    public long v;
    public final fh7 x;
    public final eh7 y;
    public final u92 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final m93 j = m93.j;
    public final int l = cn.M(4.0f);
    public final int m = cn.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public t92(u92 u92Var) {
        Drawable drawable;
        this.z = u92Var;
        h8c h8cVar = u92Var.T.M;
        if (h8cVar != null) {
            drawable = h8cVar.getDrawable("drawableMsgOutMedia");
        } else {
            drawable = null;
        }
        this.x = (fh7) (drawable == null ? l8c.R0("drawableMsgOutMedia") : drawable);
        this.y = new eh7();
    }

    public final float a() {
        v92 v92Var = this.z.T;
        float d0 = v92.d0(v92Var);
        float f = this.g;
        float f2 = this.e;
        float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.c)) / 200.0f);
        return v92Var.getPreviewScale() * cn.V1(f, f2, this.j.getInterpolation(min)) * d0;
    }

    public final void b(p92 p92Var, boolean z) {
        long j;
        ArrayList arrayList;
        this.k = p92Var;
        if (p92Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) p92Var.g;
        p92Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = elapsedRealtime - this.c;
        long j3 = 200;
        if (j2 < 200) {
            float f = ((float) j2) / 200.0f;
            this.g = cn.V1(this.g, this.e, f);
            this.f = cn.V1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = p92Var.b / 1000.0f;
        this.e = p92Var.a;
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
            s92 s92Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            a27 a27Var = (a27) arrayList2.get(i);
            xh7 xh7Var = (xh7) hashMap.get(a27Var);
            long j4 = j3;
            int i2 = i;
            this.i = Math.max(this.i, a27Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                s92 s92Var2 = (s92) arrayList.get(i3);
                if (s92Var2.b == a27Var) {
                    s92Var = s92Var2;
                    break;
                }
                i3++;
            }
            if (s92Var == null) {
                s92 s92Var3 = new s92(this);
                s92Var3.f(a27Var);
                s92Var3.d(p92Var, xh7Var, z);
                arrayList.add(s92Var3);
            } else {
                s92Var.d(p92Var, xh7Var, z);
            }
            i = i2 + 1;
            j3 = j4;
        }
        long j5 = j3;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            s92 s92Var4 = (s92) arrayList.get(i4);
            if (!hashMap.containsKey(s92Var4.b)) {
                if (s92Var4.k <= 0.0f && s92Var4.h + j5 <= elapsedRealtime) {
                    x8b x8bVar = s92Var4.s;
                    if (x8bVar != null) {
                        x8bVar.b(s92Var4.O.z);
                        s92Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                } else {
                    s92Var4.d(null, null, z);
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
