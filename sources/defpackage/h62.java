package defpackage;

import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
public final class h62 {
    public long i;
    public d62 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public mob u;
    public long v;
    public final a67 x;
    public final z57 y;
    public final i62 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final v43 j = v43.j;
    public final int l = hl.M(4.0f);
    public final int m = hl.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public h62(i62 i62Var) {
        Drawable drawable;
        this.z = i62Var;
        trb trbVar = i62Var.Q.n;
        if (trbVar != null) {
            drawable = trbVar.getDrawable("drawableMsgOutMedia");
        } else {
            drawable = null;
        }
        this.x = (a67) (drawable == null ? xrb.P0("drawableMsgOutMedia") : drawable);
        this.y = new z57();
    }

    public final float a() {
        Point point = hl.q;
        float S1 = hl.S1(this.g, this.e, this.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.c)) / 200.0f)));
        return this.z.Q.getPreviewScale() * S1 * Math.max(point.x, point.y) * 0.5f;
    }

    public final void b(d62 d62Var, boolean z) {
        long j;
        ArrayList arrayList;
        this.k = d62Var;
        if (d62Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) d62Var.g;
        d62Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = elapsedRealtime - this.c;
        long j3 = 200;
        if (j2 < 200) {
            float f = ((float) j2) / 200.0f;
            this.g = hl.S1(this.g, this.e, f);
            this.f = hl.S1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = d62Var.b / 1000.0f;
        this.e = d62Var.a;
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
            g62 g62Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            uq6 uq6Var = (uq6) arrayList2.get(i);
            s67 s67Var = (s67) hashMap.get(uq6Var);
            long j4 = j3;
            int i2 = i;
            this.i = Math.max(this.i, uq6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                g62 g62Var2 = (g62) arrayList.get(i3);
                if (g62Var2.b == uq6Var) {
                    g62Var = g62Var2;
                    break;
                }
                i3++;
            }
            if (g62Var == null) {
                g62 g62Var3 = new g62(this);
                g62Var3.f(uq6Var);
                g62Var3.d(d62Var, s67Var, z);
                arrayList.add(g62Var3);
            } else {
                g62Var.d(d62Var, s67Var, z);
            }
            i = i2 + 1;
            j3 = j4;
        }
        long j5 = j3;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            g62 g62Var4 = (g62) arrayList.get(i4);
            if (!hashMap.containsKey(g62Var4.b)) {
                if (g62Var4.k <= 0.0f && g62Var4.h + j5 <= elapsedRealtime) {
                    gta gtaVar = g62Var4.s;
                    if (gtaVar != null) {
                        gtaVar.b(g62Var4.O.z);
                        g62Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                } else {
                    g62Var4.d(null, null, z);
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
