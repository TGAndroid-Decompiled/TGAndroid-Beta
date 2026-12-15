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
public final class u9b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public jcc l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public u9b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new t9b(this));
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
        paint.setColor(cyb.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            jcc jccVar = new jcc(i2);
            this.l = jccVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < jccVar.b; i5++) {
                jcc.d((float[]) jccVar.d, i5, 0.0f, 0.0f, width, height);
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
        if (!ye6.e(131072)) {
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
                t9b t9bVar = (t9b) arrayList.get(i3);
                float f3 = t9bVar.i * t9bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                jcc jccVar = this.l;
                float f6 = t9bVar.a;
                float f7 = t9bVar.b;
                jcc.d((float[]) jccVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.s(i3, hp2.o(i, (int) (Utilities.l(t9bVar.h * f) * 255.0f)));
            }
            t4.c(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                t9b t9bVar2 = (t9b) arrayList.get(i4);
                float f8 = t9bVar2.h * f;
                u9b u9bVar = t9bVar2.j;
                Paint paint = u9bVar.f;
                Rect rect = u9bVar.g;
                Bitmap bitmap2 = u9bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) ds1.i((bitmap2.getWidth() / f2) * t9bVar2.i, t9bVar2.e, f8, t9bVar2.a), (int) ds1.i((bitmap2.getHeight() / f2) * t9bVar2.i, t9bVar2.e, f8, t9bVar2.b), (int) o40.y((bitmap2.getWidth() / f2) * t9bVar2.i, t9bVar2.e, f8, t9bVar2.a), (int) o40.y((bitmap2.getHeight() / f9) * t9bVar2.i, t9bVar2.e, f8, t9bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(t9b t9bVar, long j, boolean z) {
        long j2;
        t9bVar.f = j;
        oed oedVar = Utilities.c;
        t9bVar.g = bm.X1(oedVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            t9bVar.f -= Utilities.l(oedVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        t9bVar.a = bm.U1(rectF.left, rectF.right, oedVar.nextFloat());
        t9bVar.b = bm.U1(rectF.top, rectF.bottom, oedVar.nextFloat());
        if (this.a == 0) {
            t9bVar.c = bm.M(bm.U1(-7.0f, -18.0f, oedVar.nextFloat()));
            t9bVar.d = bm.M(bm.U1(-2.0f, 2.0f, oedVar.nextFloat()));
        } else {
            t9bVar.c = rectF.centerX() - t9bVar.a;
            t9bVar.d = rectF.centerY() - t9bVar.b;
            float f = t9bVar.c;
            float f2 = t9bVar.d;
            float M = bm.M(bm.U1(1.0f, 4.0f, oedVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            t9bVar.c *= M;
            t9bVar.d *= M;
        }
        t9bVar.i = bm.U1(0.4f, 1.0f, oedVar.nextFloat());
        t9bVar.e = bm.U1(0.8f, 1.2f, oedVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (ye6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                t9b t9bVar = (t9b) arrayList.get(i);
                long j = t9bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - t9bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(t9bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                t9bVar.a = (t9bVar.c * min) + t9bVar.a;
                t9bVar.b = (t9bVar.d * min) + t9bVar.b;
                float f2 = 4.0f * f;
                t9bVar.h = f2 - (f * f2);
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
                    t9b t9bVar = (t9b) arrayList.get(i);
                    if (!this.c.contains((int) t9bVar.a, (int) t9bVar.b)) {
                        c(t9bVar, currentTimeMillis, this.k);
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
