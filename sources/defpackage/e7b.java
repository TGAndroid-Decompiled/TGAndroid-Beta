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
public final class e7b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public p9c l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public e7b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new d7b(this));
        }
        int M = pl.M(10.0f);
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
        paint.setColor(lvb.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            p9c p9cVar = new p9c(i2);
            this.l = p9cVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < p9cVar.b; i5++) {
                p9c.d((float[]) p9cVar.d, i5, 0.0f, 0.0f, width, height);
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
        if (!rc6.e(131072)) {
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
                d7b d7bVar = (d7b) arrayList.get(i3);
                float f3 = d7bVar.i * d7bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                p9c p9cVar = this.l;
                float f6 = d7bVar.a;
                float f7 = d7bVar.b;
                p9c.d((float[]) p9cVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.s(i3, mo2.o(i, (int) (Utilities.l(d7bVar.h * f) * 255.0f)));
            }
            t4.b(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                d7b d7bVar2 = (d7b) arrayList.get(i4);
                float f8 = d7bVar2.h * f;
                e7b e7bVar = d7bVar2.j;
                Paint paint = e7bVar.f;
                Rect rect = e7bVar.g;
                Bitmap bitmap2 = e7bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) cq1.g((bitmap2.getWidth() / f2) * d7bVar2.i, d7bVar2.e, f8, d7bVar2.a), (int) cq1.g((bitmap2.getHeight() / f2) * d7bVar2.i, d7bVar2.e, f8, d7bVar2.b), (int) a10.x((bitmap2.getWidth() / f2) * d7bVar2.i, d7bVar2.e, f8, d7bVar2.a), (int) a10.x((bitmap2.getHeight() / f9) * d7bVar2.i, d7bVar2.e, f8, d7bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(d7b d7bVar, long j, boolean z) {
        long j2;
        d7bVar.f = j;
        vbd vbdVar = Utilities.c;
        d7bVar.g = pl.W1(vbdVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            d7bVar.f -= Utilities.l(vbdVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        d7bVar.a = pl.T1(rectF.left, rectF.right, vbdVar.nextFloat());
        d7bVar.b = pl.T1(rectF.top, rectF.bottom, vbdVar.nextFloat());
        if (this.a == 0) {
            d7bVar.c = pl.M(pl.T1(-7.0f, -18.0f, vbdVar.nextFloat()));
            d7bVar.d = pl.M(pl.T1(-2.0f, 2.0f, vbdVar.nextFloat()));
        } else {
            d7bVar.c = rectF.centerX() - d7bVar.a;
            d7bVar.d = rectF.centerY() - d7bVar.b;
            float f = d7bVar.c;
            float f2 = d7bVar.d;
            float M = pl.M(pl.T1(1.0f, 4.0f, vbdVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            d7bVar.c *= M;
            d7bVar.d *= M;
        }
        d7bVar.i = pl.T1(0.4f, 1.0f, vbdVar.nextFloat());
        d7bVar.e = pl.T1(0.8f, 1.2f, vbdVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (rc6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                d7b d7bVar = (d7b) arrayList.get(i);
                long j = d7bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - d7bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(d7bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                d7bVar.a = (d7bVar.c * min) + d7bVar.a;
                d7bVar.b = (d7bVar.d * min) + d7bVar.b;
                float f2 = 4.0f * f;
                d7bVar.h = f2 - (f * f2);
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
                    d7b d7bVar = (d7b) arrayList.get(i);
                    if (!this.c.contains((int) d7bVar.a, (int) d7bVar.b)) {
                        c(d7bVar, currentTimeMillis, this.k);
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
