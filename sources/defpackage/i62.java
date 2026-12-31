package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
public final class i62 {
    public long i;
    public e62 k;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public ore u;
    public long v;
    public final c77 x;
    public final b77 y;
    public final j62 z;
    public float a = 0.0f;
    public int b = 0;
    public long c = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public final ArrayList h = new ArrayList();
    public final t43 j = t43.j;
    public final int l = pm.M(4.0f);
    public final int m = pm.M(2.0f) / 2;
    public final RectF t = new RectF();
    public final Paint w = new Paint(1);

    public i62(j62 j62Var) {
        Drawable drawable;
        this.z = j62Var;
        wue wueVar = j62Var.T.M;
        if (wueVar != null) {
            drawable = wueVar.getDrawable("drawableMsgOutMedia");
        } else {
            drawable = null;
        }
        this.x = (c77) (drawable == null ? ave.R0("drawableMsgOutMedia") : drawable);
        this.y = new b77();
    }

    public final float a() {
        k62 k62Var = this.z.T;
        float d0 = k62.d0(k62Var);
        float f = this.g;
        float f2 = this.e;
        float min = Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.c)) / 200.0f);
        return k62Var.getPreviewScale() * pm.V1(f, f2, this.j.getInterpolation(min)) * d0;
    }

    public final void b(e62 e62Var, boolean z) {
        long j;
        ArrayList arrayList;
        this.k = e62Var;
        if (e62Var == null) {
            return;
        }
        HashMap hashMap = (HashMap) e62Var.g;
        e62Var.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = elapsedRealtime - this.c;
        long j3 = 200;
        if (j2 < 200) {
            float f = ((float) j2) / 200.0f;
            this.g = pm.V1(this.g, this.e, f);
            this.f = pm.V1(this.f, this.d, f);
        } else {
            this.g = this.e;
            this.f = this.d;
        }
        this.d = e62Var.b / 1000.0f;
        this.e = e62Var.a;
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
            h62 h62Var = null;
            arrayList = this.h;
            if (i >= size) {
                break;
            }
            ds6 ds6Var = (ds6) arrayList2.get(i);
            r77 r77Var = (r77) hashMap.get(ds6Var);
            long j4 = j3;
            int i2 = i;
            this.i = Math.max(this.i, ds6Var.N);
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                h62 h62Var2 = (h62) arrayList.get(i3);
                if (h62Var2.b == ds6Var) {
                    h62Var = h62Var2;
                    break;
                }
                i3++;
            }
            if (h62Var == null) {
                h62 h62Var3 = new h62(this);
                h62Var3.f(ds6Var);
                h62Var3.d(e62Var, r77Var, z);
                arrayList.add(h62Var3);
            } else {
                h62Var.d(e62Var, r77Var, z);
            }
            i = i2 + 1;
            j3 = j4;
        }
        long j5 = j3;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            h62 h62Var4 = (h62) arrayList.get(i4);
            if (!hashMap.containsKey(h62Var4.b)) {
                if (h62Var4.k <= 0.0f && h62Var4.h + j5 <= elapsedRealtime) {
                    rsa rsaVar = h62Var4.s;
                    if (rsaVar != null) {
                        rsaVar.b(h62Var4.O.z);
                        h62Var4.s = null;
                    }
                    arrayList.remove(i4);
                    i4--;
                    size3--;
                } else {
                    h62Var4.d(null, null, z);
                }
            }
            i4++;
        }
        this.z.invalidate();
    }
}
