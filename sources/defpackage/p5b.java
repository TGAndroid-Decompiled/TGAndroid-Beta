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
public final class p5b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public a8c l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public p5b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new o5b(this));
        }
        int M = ol.M(10.0f);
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
        paint.setColor(wtb.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            a8c a8cVar = new a8c(i2);
            this.l = a8cVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < a8cVar.b; i5++) {
                a8c.d((float[]) a8cVar.d, i5, 0.0f, 0.0f, width, height);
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
        if (!fc6.e(131072)) {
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
                o5b o5bVar = (o5b) arrayList.get(i3);
                float f3 = o5bVar.i * o5bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                a8c a8cVar = this.l;
                float f6 = o5bVar.a;
                float f7 = o5bVar.b;
                a8c.d((float[]) a8cVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.s(i3, lo2.o(i, (int) (Utilities.l(o5bVar.h * f) * 255.0f)));
            }
            t4.b(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                o5b o5bVar2 = (o5b) arrayList.get(i4);
                float f8 = o5bVar2.h * f;
                p5b p5bVar = o5bVar2.j;
                Paint paint = p5bVar.f;
                Rect rect = p5bVar.g;
                Bitmap bitmap2 = p5bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) cq1.v((bitmap2.getWidth() / f2) * o5bVar2.i, o5bVar2.e, f8, o5bVar2.a), (int) cq1.v((bitmap2.getHeight() / f2) * o5bVar2.i, o5bVar2.e, f8, o5bVar2.b), (int) z00.x((bitmap2.getWidth() / f2) * o5bVar2.i, o5bVar2.e, f8, o5bVar2.a), (int) z00.x((bitmap2.getHeight() / f9) * o5bVar2.i, o5bVar2.e, f8, o5bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(o5b o5bVar, long j, boolean z) {
        long j2;
        o5bVar.f = j;
        gad gadVar = Utilities.c;
        o5bVar.g = ol.V1(gadVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            o5bVar.f -= Utilities.l(gadVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        o5bVar.a = ol.S1(rectF.left, rectF.right, gadVar.nextFloat());
        o5bVar.b = ol.S1(rectF.top, rectF.bottom, gadVar.nextFloat());
        if (this.a == 0) {
            o5bVar.c = ol.M(ol.S1(-7.0f, -18.0f, gadVar.nextFloat()));
            o5bVar.d = ol.M(ol.S1(-2.0f, 2.0f, gadVar.nextFloat()));
        } else {
            o5bVar.c = rectF.centerX() - o5bVar.a;
            o5bVar.d = rectF.centerY() - o5bVar.b;
            float f = o5bVar.c;
            float f2 = o5bVar.d;
            float M = ol.M(ol.S1(1.0f, 4.0f, gadVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            o5bVar.c *= M;
            o5bVar.d *= M;
        }
        o5bVar.i = ol.S1(0.4f, 1.0f, gadVar.nextFloat());
        o5bVar.e = ol.S1(0.8f, 1.2f, gadVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (fc6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                o5b o5bVar = (o5b) arrayList.get(i);
                long j = o5bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - o5bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(o5bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                o5bVar.a = (o5bVar.c * min) + o5bVar.a;
                o5bVar.b = (o5bVar.d * min) + o5bVar.b;
                float f2 = 4.0f * f;
                o5bVar.h = f2 - (f * f2);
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
                    o5b o5bVar = (o5b) arrayList.get(i);
                    if (!this.c.contains((int) o5bVar.a, (int) o5bVar.b)) {
                        c(o5bVar, currentTimeMillis, this.k);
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
