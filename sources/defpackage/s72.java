package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
public final class s72 {
    public long i;
    public o72 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public hsb u;
    public long v;
    public final j87 x;
    public final i87 y;
    public final t72 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final n63 j = n63.j;
    public final int l = ul.M(4.0f);
    public final int m = ul.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public s72(t72 t72Var) {
        Drawable drawable;
        this.z = t72Var;
        nvb nvbVar = t72Var.Q.J;
        if (nvbVar != null) {
            drawable = nvbVar.getDrawable("drawableMsgOutMedia");
        } else {
            drawable = null;
        }
        this.x = (j87) (drawable == null ? svb.Q0("drawableMsgOutMedia") : drawable);
        this.y = new i87();
    }

    public final float a() {
        u72 u72Var = this.z.Q;
        float d0 = u72.d0(u72Var);
        float f = this.g;
        float f2 = this.e;
        float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.c)) / 200.0f);
        return u72Var.getPreviewScale() * ul.T1(f, f2, this.j.getInterpolation(min)) * d0;
    }

    public final void b(o72 o72Var, boolean z) {
        long j;
        ArrayList arrayList;
        this.k = o72Var;
        if (o72Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) o72Var.g;
        o72Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = elapsedRealtime - this.c;
        long j3 = 200;
        if (j2 < 200) {
            float f = ((float) j2) / 200.0f;
            this.g = ul.T1(this.g, this.e, f);
            this.f = ul.T1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = o72Var.b / 1000.0f;
        this.e = o72Var.a;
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
            r72 r72Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            ct6 ct6Var = (ct6) arrayList2.get(i);
            c97 c97Var = (c97) hashMap.get(ct6Var);
            long j4 = j3;
            int i2 = i;
            this.i = Math.max(this.i, ct6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                r72 r72Var2 = (r72) arrayList.get(i3);
                if (r72Var2.b == ct6Var) {
                    r72Var = r72Var2;
                    break;
                }
                i3++;
            }
            if (r72Var == null) {
                r72 r72Var3 = new r72(this);
                r72Var3.f(ct6Var);
                r72Var3.d(o72Var, c97Var, z);
                arrayList.add(r72Var3);
            } else {
                r72Var.d(o72Var, c97Var, z);
            }
            i = i2 + 1;
            j3 = j4;
        }
        long j5 = j3;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            r72 r72Var4 = (r72) arrayList.get(i4);
            if (!hashMap.containsKey(r72Var4.b)) {
                if (r72Var4.k <= 0.0f && r72Var4.h + j5 <= elapsedRealtime) {
                    zwa zwaVar = r72Var4.s;
                    if (zwaVar != null) {
                        zwaVar.b(r72Var4.O.z);
                        r72Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                } else {
                    r72Var4.d(null, null, z);
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
