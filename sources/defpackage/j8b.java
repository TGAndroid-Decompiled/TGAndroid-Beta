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
public final class j8b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public pac l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public j8b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new i8b(this));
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
        paint.setColor(nwb.r1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            pac pacVar = new pac(i2);
            this.l = pacVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < pacVar.b; i5++) {
                pac.d((float[]) pacVar.d, i5, 0.0f, 0.0f, width, height);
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
        if (!be6.e(131072)) {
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
                i8b i8bVar = (i8b) arrayList.get(i3);
                float f3 = i8bVar.i * i8bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                pac pacVar = this.l;
                float f6 = i8bVar.a;
                float f7 = i8bVar.b;
                pac.d((float[]) pacVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.s(i3, vo2.o(i, (int) (Utilities.l(i8bVar.h * f) * 255.0f)));
            }
            t4.c(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                i8b i8bVar2 = (i8b) arrayList.get(i4);
                float f8 = i8bVar2.h * f;
                j8b j8bVar = i8bVar2.j;
                Paint paint = j8bVar.f;
                Rect rect = j8bVar.g;
                Bitmap bitmap2 = j8bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) nq1.h((bitmap2.getWidth() / f2) * i8bVar2.i, i8bVar2.e, f8, i8bVar2.a), (int) nq1.h((bitmap2.getHeight() / f2) * i8bVar2.i, i8bVar2.e, f8, i8bVar2.b), (int) k10.x((bitmap2.getWidth() / f2) * i8bVar2.i, i8bVar2.e, f8, i8bVar2.a), (int) k10.x((bitmap2.getHeight() / f9) * i8bVar2.i, i8bVar2.e, f8, i8bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(i8b i8bVar, long j, boolean z) {
        long j2;
        i8bVar.f = j;
        ucd ucdVar = Utilities.c;
        i8bVar.g = bm.X1(ucdVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            i8bVar.f -= Utilities.l(ucdVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        i8bVar.a = bm.U1(rectF.left, rectF.right, ucdVar.nextFloat());
        i8bVar.b = bm.U1(rectF.top, rectF.bottom, ucdVar.nextFloat());
        if (this.a == 0) {
            i8bVar.c = bm.M(bm.U1(-7.0f, -18.0f, ucdVar.nextFloat()));
            i8bVar.d = bm.M(bm.U1(-2.0f, 2.0f, ucdVar.nextFloat()));
        } else {
            i8bVar.c = rectF.centerX() - i8bVar.a;
            i8bVar.d = rectF.centerY() - i8bVar.b;
            float f = i8bVar.c;
            float f2 = i8bVar.d;
            float M = bm.M(bm.U1(1.0f, 4.0f, ucdVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            i8bVar.c *= M;
            i8bVar.d *= M;
        }
        i8bVar.i = bm.U1(0.4f, 1.0f, ucdVar.nextFloat());
        i8bVar.e = bm.U1(0.8f, 1.2f, ucdVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (be6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                i8b i8bVar = (i8b) arrayList.get(i);
                long j = i8bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - i8bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(i8bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                i8bVar.a = (i8bVar.c * min) + i8bVar.a;
                i8bVar.b = (i8bVar.d * min) + i8bVar.b;
                float f2 = 4.0f * f;
                i8bVar.h = f2 - (f * f2);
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
                    i8b i8bVar = (i8b) arrayList.get(i);
                    if (!this.c.contains((int) i8bVar.a, (int) i8bVar.b)) {
                        c(i8bVar, currentTimeMillis, this.k);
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
