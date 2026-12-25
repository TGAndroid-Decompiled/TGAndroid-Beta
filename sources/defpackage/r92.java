package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
public final class r92 {
    public long i;
    public n92 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public t3c u;
    public long v;
    public final qg7 x;
    public final pg7 y;
    public final s92 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final k93 j = k93.j;
    public final int l = cn.M(4.0f);
    public final int m = cn.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public r92(s92 s92Var) {
        Drawable drawable;
        this.z = s92Var;
        z6c z6cVar = s92Var.T.M;
        if (z6cVar != null) {
            drawable = z6cVar.getDrawable("drawableMsgOutMedia");
        } else {
            drawable = null;
        }
        this.x = (qg7) (drawable == null ? d7c.R0("drawableMsgOutMedia") : drawable);
        this.y = new pg7();
    }

    public final float a() {
        t92 t92Var = this.z.T;
        float d0 = t92.d0(t92Var);
        float f = this.g;
        float f2 = this.e;
        float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.c)) / 200.0f);
        return t92Var.getPreviewScale() * cn.V1(f, f2, this.j.getInterpolation(min)) * d0;
    }

    public final void b(n92 n92Var, boolean z) {
        long j;
        ArrayList arrayList;
        this.k = n92Var;
        if (n92Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) n92Var.g;
        n92Var.a();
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
        this.d = n92Var.b / 1000.0f;
        this.e = n92Var.a;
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
            q92 q92Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            l17 l17Var = (l17) arrayList2.get(i);
            ih7 ih7Var = (ih7) hashMap.get(l17Var);
            long j4 = j3;
            int i2 = i;
            this.i = Math.max(this.i, l17Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                q92 q92Var2 = (q92) arrayList.get(i3);
                if (q92Var2.b == l17Var) {
                    q92Var = q92Var2;
                    break;
                }
                i3++;
            }
            if (q92Var == null) {
                q92 q92Var3 = new q92(this);
                q92Var3.f(l17Var);
                q92Var3.d(n92Var, ih7Var, z);
                arrayList.add(q92Var3);
            } else {
                q92Var.d(n92Var, ih7Var, z);
            }
            i = i2 + 1;
            j3 = j4;
        }
        long j5 = j3;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            q92 q92Var4 = (q92) arrayList.get(i4);
            if (!hashMap.containsKey(q92Var4.b)) {
                if (q92Var4.k <= 0.0f && q92Var4.h + j5 <= elapsedRealtime) {
                    y7b y7bVar = q92Var4.s;
                    if (y7bVar != null) {
                        y7bVar.b(q92Var4.O.z);
                        q92Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                } else {
                    q92Var4.d(null, null, z);
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
