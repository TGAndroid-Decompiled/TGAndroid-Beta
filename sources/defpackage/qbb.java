package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class qbb {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public bs6 l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public qbb(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new pbb(this));
        }
        int M = bm.M(10.0f);
        Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
        this.d = createBitmap;
        Path path = new Path();
        float f = M >> 1;
        int i4 = (int) (0.85f * f);
        path.moveTo(0.0f, f);
        float f2 = i4;
        path.lineTo(f2, f2);
        path.lineTo(f, 0.0f);
        float f3 = M - i4;
        path.lineTo(f3, f2);
        float f4 = M;
        path.lineTo(f4, f);
        path.lineTo(f3, f3);
        path.lineTo(f, f4);
        path.lineTo(f2, f3);
        path.lineTo(0.0f, f);
        path.close();
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(p0c.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            bs6 bs6Var = new bs6(i2);
            this.l = bs6Var;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < bs6Var.b; i5++) {
                bs6.d(0.0f, 0.0f, width, height, i5, (float[]) bs6Var.d);
            }
            this.m = t4.a(createBitmap);
            return;
        }
        this.l = null;
        this.m = null;
    }

    public final void a(Canvas canvas, int i) {
        b(canvas, i, 1.0f);
    }

    public final void b(Canvas canvas, int i, float f) {
        if (!nf6.e(131072)) {
            return;
        }
        int i2 = this.j;
        ArrayList arrayList = this.b;
        int min = Math.min(i2, arrayList.size());
        float f2 = 2.0f;
        if (this.l != null) {
            Bitmap bitmap = this.d;
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            for (int i3 = 0; i3 < min; i3++) {
                pbb pbbVar = (pbb) arrayList.get(i3);
                float f3 = pbbVar.i * pbbVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                bs6 bs6Var = this.l;
                float f6 = pbbVar.a;
                float f7 = pbbVar.b;
                bs6.d(f6 - f4, f7 - f5, f4 + f6, f5 + f7, i3, (float[]) bs6Var.c);
                this.l.v(i3, fp2.p(i, (int) (Utilities.l(pbbVar.h * f) * 255.0f)));
            }
            t4.b(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                pbb pbbVar2 = (pbb) arrayList.get(i4);
                float f8 = pbbVar2.h * f;
                qbb qbbVar = pbbVar2.j;
                Paint paint = qbbVar.f;
                Rect rect = qbbVar.g;
                Bitmap bitmap2 = qbbVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) xr1.i((bitmap2.getWidth() / f2) * pbbVar2.i, pbbVar2.e, f8, pbbVar2.a), (int) xr1.i((bitmap2.getHeight() / f2) * pbbVar2.i, pbbVar2.e, f8, pbbVar2.b), (int) o40.y((bitmap2.getWidth() / f2) * pbbVar2.i, pbbVar2.e, f8, pbbVar2.a), (int) o40.y((bitmap2.getHeight() / f9) * pbbVar2.i, pbbVar2.e, f8, pbbVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(pbb pbbVar, long j, boolean z) {
        long j2;
        pbbVar.f = j;
        cid cidVar = Utilities.c;
        pbbVar.g = bm.Y1(cidVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            pbbVar.f -= Utilities.l(cidVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        pbbVar.a = bm.V1(rectF.left, rectF.right, cidVar.nextFloat());
        pbbVar.b = bm.V1(rectF.top, rectF.bottom, cidVar.nextFloat());
        if (this.a == 0) {
            pbbVar.c = bm.M(bm.V1(-7.0f, -18.0f, cidVar.nextFloat()));
            pbbVar.d = bm.M(bm.V1(-2.0f, 2.0f, cidVar.nextFloat()));
        } else {
            pbbVar.c = rectF.centerX() - pbbVar.a;
            pbbVar.d = rectF.centerY() - pbbVar.b;
            float f = pbbVar.c;
            float f2 = pbbVar.d;
            float M = bm.M(bm.V1(1.0f, 4.0f, cidVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            pbbVar.c *= M;
            pbbVar.d *= M;
        }
        pbbVar.i = bm.V1(0.4f, 1.0f, cidVar.nextFloat());
        pbbVar.e = bm.V1(0.8f, 1.2f, cidVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (nf6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                pbb pbbVar = (pbb) arrayList.get(i);
                long j = pbbVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - pbbVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(pbbVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                pbbVar.a = (pbbVar.c * min) + pbbVar.a;
                pbbVar.b = (pbbVar.d * min) + pbbVar.b;
                float f2 = 4.0f * f;
                pbbVar.h = f2 - (f * f2);
                i++;
            }
            this.o = currentTimeMillis;
            long j2 = this.n;
            if (j2 == 0 || j2 - currentTimeMillis >= 66) {
                this.n = currentTimeMillis;
                return true;
            }
        }
        return false;
    }

    public final void e() {
        if (this.a == 2) {
            long currentTimeMillis = System.currentTimeMillis();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.b;
                if (i < arrayList.size()) {
                    pbb pbbVar = (pbb) arrayList.get(i);
                    if (!this.c.contains((int) pbbVar.a, (int) pbbVar.b)) {
                        c(pbbVar, currentTimeMillis, this.k);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        this.c.set(i, i2, i3, i4);
        e();
    }

    public final void g(RectF rectF) {
        this.c.set(rectF);
        e();
    }
}
