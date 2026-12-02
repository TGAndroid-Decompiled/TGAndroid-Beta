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
public final class q5b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public b8c l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public q5b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new p5b(this));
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
        paint.setColor(xtb.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            b8c b8cVar = new b8c(i2);
            this.l = b8cVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < b8cVar.b; i5++) {
                b8c.d((float[]) b8cVar.d, i5, 0.0f, 0.0f, width, height);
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
        if (!gc6.e(131072)) {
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
                p5b p5bVar = (p5b) arrayList.get(i3);
                float f3 = p5bVar.i * p5bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                b8c b8cVar = this.l;
                float f6 = p5bVar.a;
                float f7 = p5bVar.b;
                b8c.d((float[]) b8cVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.s(i3, lo2.o(i, (int) (Utilities.l(p5bVar.h * f) * 255.0f)));
            }
            t4.b(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                p5b p5bVar2 = (p5b) arrayList.get(i4);
                float f8 = p5bVar2.h * f;
                q5b q5bVar = p5bVar2.j;
                Paint paint = q5bVar.f;
                Rect rect = q5bVar.g;
                Bitmap bitmap2 = q5bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) cq1.v((bitmap2.getWidth() / f2) * p5bVar2.i, p5bVar2.e, f8, p5bVar2.a), (int) cq1.v((bitmap2.getHeight() / f2) * p5bVar2.i, p5bVar2.e, f8, p5bVar2.b), (int) z00.x((bitmap2.getWidth() / f2) * p5bVar2.i, p5bVar2.e, f8, p5bVar2.a), (int) z00.x((bitmap2.getHeight() / f9) * p5bVar2.i, p5bVar2.e, f8, p5bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(p5b p5bVar, long j, boolean z) {
        long j2;
        p5bVar.f = j;
        had hadVar = Utilities.c;
        p5bVar.g = ol.V1(hadVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            p5bVar.f -= Utilities.l(hadVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        p5bVar.a = ol.S1(rectF.left, rectF.right, hadVar.nextFloat());
        p5bVar.b = ol.S1(rectF.top, rectF.bottom, hadVar.nextFloat());
        if (this.a == 0) {
            p5bVar.c = ol.M(ol.S1(-7.0f, -18.0f, hadVar.nextFloat()));
            p5bVar.d = ol.M(ol.S1(-2.0f, 2.0f, hadVar.nextFloat()));
        } else {
            p5bVar.c = rectF.centerX() - p5bVar.a;
            p5bVar.d = rectF.centerY() - p5bVar.b;
            float f = p5bVar.c;
            float f2 = p5bVar.d;
            float M = ol.M(ol.S1(1.0f, 4.0f, hadVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            p5bVar.c *= M;
            p5bVar.d *= M;
        }
        p5bVar.i = ol.S1(0.4f, 1.0f, hadVar.nextFloat());
        p5bVar.e = ol.S1(0.8f, 1.2f, hadVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (gc6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                p5b p5bVar = (p5b) arrayList.get(i);
                long j = p5bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - p5bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(p5bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                p5bVar.a = (p5bVar.c * min) + p5bVar.a;
                p5bVar.b = (p5bVar.d * min) + p5bVar.b;
                float f2 = 4.0f * f;
                p5bVar.h = f2 - (f * f2);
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
                    p5b p5bVar = (p5b) arrayList.get(i);
                    if (!this.c.contains((int) p5bVar.a, (int) p5bVar.b)) {
                        c(p5bVar, currentTimeMillis, this.k);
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
