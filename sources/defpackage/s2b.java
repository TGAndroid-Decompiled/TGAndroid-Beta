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
public final class s2b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public e5c l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public s2b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new r2b(this));
        }
        int L = hm.L(10.0f);
        Bitmap createBitmap = Bitmap.createBitmap(L, L, Bitmap.Config.ARGB_8888);
        this.d = createBitmap;
        Path path = new Path();
        float f = L >> 1;
        int i4 = (int) (0.85f * f);
        path.moveTo(0.0f, f);
        float f2 = i4;
        path.lineTo(f2, f2);
        path.lineTo(f, 0.0f);
        float f3 = L - i4;
        path.lineTo(f3, f2);
        float f4 = L;
        path.lineTo(f4, f);
        path.lineTo(f3, f3);
        path.lineTo(f, f4);
        path.lineTo(f2, f3);
        path.lineTo(0.0f, f);
        path.close();
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColor(brb.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            e5c e5cVar = new e5c(i2);
            this.l = e5cVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < e5cVar.b; i5++) {
                e5c.d((float[]) e5cVar.d, i5, 0.0f, 0.0f, width, height);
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
        if (!ga6.e(131072)) {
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
                r2b r2bVar = (r2b) arrayList.get(i3);
                float f3 = r2bVar.i * r2bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                e5c e5cVar = this.l;
                float f6 = r2bVar.a;
                float f7 = r2bVar.b;
                e5c.d((float[]) e5cVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.s(i3, co2.p(i, (int) (Utilities.l(r2bVar.h * f) * 255.0f)));
            }
            t4.b(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                r2b r2bVar2 = (r2b) arrayList.get(i4);
                float f8 = r2bVar2.h * f;
                s2b s2bVar = r2bVar2.j;
                Paint paint = s2bVar.f;
                Rect rect = s2bVar.g;
                Bitmap bitmap2 = s2bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) bq1.v((bitmap2.getWidth() / f2) * r2bVar2.i, r2bVar2.e, f8, r2bVar2.a), (int) bq1.v((bitmap2.getHeight() / f2) * r2bVar2.i, r2bVar2.e, f8, r2bVar2.b), (int) b10.x((bitmap2.getWidth() / f2) * r2bVar2.i, r2bVar2.e, f8, r2bVar2.a), (int) b10.x((bitmap2.getHeight() / f9) * r2bVar2.i, r2bVar2.e, f8, r2bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(r2b r2bVar, long j, boolean z) {
        long j2;
        r2bVar.f = j;
        y6d y6dVar = Utilities.c;
        r2bVar.g = hm.U1(y6dVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            r2bVar.f -= Utilities.l(y6dVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        r2bVar.a = hm.R1(rectF.left, rectF.right, y6dVar.nextFloat());
        r2bVar.b = hm.R1(rectF.top, rectF.bottom, y6dVar.nextFloat());
        if (this.a == 0) {
            r2bVar.c = hm.L(hm.R1(-7.0f, -18.0f, y6dVar.nextFloat()));
            r2bVar.d = hm.L(hm.R1(-2.0f, 2.0f, y6dVar.nextFloat()));
        } else {
            r2bVar.c = rectF.centerX() - r2bVar.a;
            r2bVar.d = rectF.centerY() - r2bVar.b;
            float f = r2bVar.c;
            float f2 = r2bVar.d;
            float L = hm.L(hm.R1(1.0f, 4.0f, y6dVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            r2bVar.c *= L;
            r2bVar.d *= L;
        }
        r2bVar.i = hm.R1(0.4f, 1.0f, y6dVar.nextFloat());
        r2bVar.e = hm.R1(0.8f, 1.2f, y6dVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (ga6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                r2b r2bVar = (r2b) arrayList.get(i);
                long j = r2bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - r2bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(r2bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                r2bVar.a = (r2bVar.c * min) + r2bVar.a;
                r2bVar.b = (r2bVar.d * min) + r2bVar.b;
                float f2 = 4.0f * f;
                r2bVar.h = f2 - (f * f2);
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
                    r2b r2bVar = (r2b) arrayList.get(i);
                    if (!this.c.contains((int) r2bVar.a, (int) r2bVar.b)) {
                        c(r2bVar, currentTimeMillis, this.k);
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
