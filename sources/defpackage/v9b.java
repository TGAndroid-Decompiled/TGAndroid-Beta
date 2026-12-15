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
public final class v9b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public lcc l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public v9b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new u9b(this));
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
        paint.setColor(eyb.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            lcc lccVar = new lcc(i2);
            this.l = lccVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < lccVar.b; i5++) {
                lcc.d((float[]) lccVar.d, i5, 0.0f, 0.0f, width, height);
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
        if (!ze6.e(131072)) {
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
                u9b u9bVar = (u9b) arrayList.get(i3);
                float f3 = u9bVar.i * u9bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                lcc lccVar = this.l;
                float f6 = u9bVar.a;
                float f7 = u9bVar.b;
                lcc.d((float[]) lccVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.s(i3, hp2.o(i, (int) (Utilities.l(u9bVar.h * f) * 255.0f)));
            }
            t4.c(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                u9b u9bVar2 = (u9b) arrayList.get(i4);
                float f8 = u9bVar2.h * f;
                v9b v9bVar = u9bVar2.j;
                Paint paint = v9bVar.f;
                Rect rect = v9bVar.g;
                Bitmap bitmap2 = v9bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) ds1.i((bitmap2.getWidth() / f2) * u9bVar2.i, u9bVar2.e, f8, u9bVar2.a), (int) ds1.i((bitmap2.getHeight() / f2) * u9bVar2.i, u9bVar2.e, f8, u9bVar2.b), (int) o40.y((bitmap2.getWidth() / f2) * u9bVar2.i, u9bVar2.e, f8, u9bVar2.a), (int) o40.y((bitmap2.getHeight() / f9) * u9bVar2.i, u9bVar2.e, f8, u9bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(u9b u9bVar, long j, boolean z) {
        long j2;
        u9bVar.f = j;
        qed qedVar = Utilities.c;
        u9bVar.g = bm.X1(qedVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            u9bVar.f -= Utilities.l(qedVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        u9bVar.a = bm.U1(rectF.left, rectF.right, qedVar.nextFloat());
        u9bVar.b = bm.U1(rectF.top, rectF.bottom, qedVar.nextFloat());
        if (this.a == 0) {
            u9bVar.c = bm.M(bm.U1(-7.0f, -18.0f, qedVar.nextFloat()));
            u9bVar.d = bm.M(bm.U1(-2.0f, 2.0f, qedVar.nextFloat()));
        } else {
            u9bVar.c = rectF.centerX() - u9bVar.a;
            u9bVar.d = rectF.centerY() - u9bVar.b;
            float f = u9bVar.c;
            float f2 = u9bVar.d;
            float M = bm.M(bm.U1(1.0f, 4.0f, qedVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            u9bVar.c *= M;
            u9bVar.d *= M;
        }
        u9bVar.i = bm.U1(0.4f, 1.0f, qedVar.nextFloat());
        u9bVar.e = bm.U1(0.8f, 1.2f, qedVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (ze6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                u9b u9bVar = (u9b) arrayList.get(i);
                long j = u9bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - u9bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(u9bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                u9bVar.a = (u9bVar.c * min) + u9bVar.a;
                u9bVar.b = (u9bVar.d * min) + u9bVar.b;
                float f2 = 4.0f * f;
                u9bVar.h = f2 - (f * f2);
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
                    u9b u9bVar = (u9b) arrayList.get(i);
                    if (!this.c.contains((int) u9bVar.a, (int) u9bVar.b)) {
                        c(u9bVar, currentTimeMillis, this.k);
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
