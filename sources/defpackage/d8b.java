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
public final class d8b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public gxe l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public d8b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new c8b(this));
        }
        int M = nm.M(10.0f);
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
        paint.setColor(aje.q1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            gxe gxeVar = new gxe(i2, (byte) 2);
            this.l = gxeVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < gxeVar.b; i5++) {
                gxe.b(0.0f, 0.0f, width, height, i5, (float[]) gxeVar.d);
            }
            this.m = t4.b(createBitmap);
            return;
        }
        this.l = null;
        this.m = null;
    }

    public final void a(Canvas canvas, int i) {
        b(canvas, i, 1.0f);
    }

    public final void b(Canvas canvas, int i, float f) {
        if (!crh.e(131072)) {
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
                c8b c8bVar = (c8b) arrayList.get(i3);
                float f3 = c8bVar.i * c8bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                gxe gxeVar = this.l;
                float f6 = c8bVar.a;
                float f7 = c8bVar.b;
                gxe.b(f6 - f4, f7 - f5, f4 + f6, f5 + f7, i3, (float[]) gxeVar.c);
                this.l.u(i3, ro2.p(i, (int) (Utilities.l(c8bVar.h * f) * 255.0f)));
            }
            t4.c(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                c8b c8bVar2 = (c8b) arrayList.get(i4);
                float f8 = c8bVar2.h * f;
                d8b d8bVar = c8bVar2.j;
                Paint paint = d8bVar.f;
                Rect rect = d8bVar.g;
                Bitmap bitmap2 = d8bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) mq1.f((bitmap2.getWidth() / f2) * c8bVar2.i, c8bVar2.e, f8, c8bVar2.a), (int) mq1.f((bitmap2.getHeight() / f2) * c8bVar2.i, c8bVar2.e, f8, c8bVar2.b), (int) h50.y((bitmap2.getWidth() / f2) * c8bVar2.i, c8bVar2.e, f8, c8bVar2.a), (int) h50.y((bitmap2.getHeight() / f9) * c8bVar2.i, c8bVar2.e, f8, c8bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, d8bVar.f);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(c8b c8bVar, long j, boolean z) {
        long j2;
        c8bVar.f = j;
        h1g h1gVar = Utilities.c;
        c8bVar.g = nm.Y1(h1gVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            c8bVar.f -= Utilities.l(h1gVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        c8bVar.a = nm.V1(rectF.left, rectF.right, h1gVar.nextFloat());
        c8bVar.b = nm.V1(rectF.top, rectF.bottom, h1gVar.nextFloat());
        if (this.a == 0) {
            c8bVar.c = nm.M(nm.V1(-7.0f, -18.0f, h1gVar.nextFloat()));
            c8bVar.d = nm.M(nm.V1(-2.0f, 2.0f, h1gVar.nextFloat()));
        } else {
            c8bVar.c = rectF.centerX() - c8bVar.a;
            c8bVar.d = rectF.centerY() - c8bVar.b;
            float f = c8bVar.c;
            float f2 = c8bVar.d;
            float M = nm.M(nm.V1(1.0f, 4.0f, h1gVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            c8bVar.c *= M;
            c8bVar.d *= M;
        }
        c8bVar.i = nm.V1(0.4f, 1.0f, h1gVar.nextFloat());
        c8bVar.e = nm.V1(0.8f, 1.2f, h1gVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (crh.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                c8b c8bVar = (c8b) arrayList.get(i);
                long j = c8bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - c8bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(c8bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                c8bVar.a = (c8bVar.c * min) + c8bVar.a;
                c8bVar.b = (c8bVar.d * min) + c8bVar.b;
                float f2 = 4.0f * f;
                c8bVar.h = f2 - (f * f2);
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
                    c8b c8bVar = (c8b) arrayList.get(i);
                    if (!this.c.contains((int) c8bVar.a, (int) c8bVar.b)) {
                        c(c8bVar, currentTimeMillis, this.k);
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
