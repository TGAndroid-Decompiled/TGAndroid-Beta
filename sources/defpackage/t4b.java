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
public final class t4b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public d7c l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public t4b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new s4b(this));
        }
        int M = gl.M(10.0f);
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
        paint.setColor(zsb.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            d7c d7cVar = new d7c(i2);
            this.l = d7cVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < d7cVar.b; i5++) {
                d7c.d((float[]) d7cVar.d, i5, 0.0f, 0.0f, width, height);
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
        if (!mb6.e(131072)) {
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
                s4b s4bVar = (s4b) arrayList.get(i3);
                float f3 = s4bVar.i * s4bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                d7c d7cVar = this.l;
                float f6 = s4bVar.a;
                float f7 = s4bVar.b;
                d7c.d((float[]) d7cVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.s(i3, yn2.o(i, (int) (Utilities.l(s4bVar.h * f) * 255.0f)));
            }
            t4.b(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                s4b s4bVar2 = (s4b) arrayList.get(i4);
                float f8 = s4bVar2.h * f;
                t4b t4bVar = s4bVar2.j;
                Paint paint = t4bVar.f;
                Rect rect = t4bVar.g;
                Bitmap bitmap2 = t4bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) pp1.v((bitmap2.getWidth() / f2) * s4bVar2.i, s4bVar2.e, f8, s4bVar2.a), (int) pp1.v((bitmap2.getHeight() / f2) * s4bVar2.i, s4bVar2.e, f8, s4bVar2.b), (int) m00.x((bitmap2.getWidth() / f2) * s4bVar2.i, s4bVar2.e, f8, s4bVar2.a), (int) m00.x((bitmap2.getHeight() / f9) * s4bVar2.i, s4bVar2.e, f8, s4bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(s4b s4bVar, long j, boolean z) {
        long j2;
        s4bVar.f = j;
        e9d e9dVar = Utilities.c;
        s4bVar.g = gl.V1(e9dVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            s4bVar.f -= Utilities.l(e9dVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        s4bVar.a = gl.S1(rectF.left, rectF.right, e9dVar.nextFloat());
        s4bVar.b = gl.S1(rectF.top, rectF.bottom, e9dVar.nextFloat());
        if (this.a == 0) {
            s4bVar.c = gl.M(gl.S1(-7.0f, -18.0f, e9dVar.nextFloat()));
            s4bVar.d = gl.M(gl.S1(-2.0f, 2.0f, e9dVar.nextFloat()));
        } else {
            s4bVar.c = rectF.centerX() - s4bVar.a;
            s4bVar.d = rectF.centerY() - s4bVar.b;
            float f = s4bVar.c;
            float f2 = s4bVar.d;
            float M = gl.M(gl.S1(1.0f, 4.0f, e9dVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            s4bVar.c *= M;
            s4bVar.d *= M;
        }
        s4bVar.i = gl.S1(0.4f, 1.0f, e9dVar.nextFloat());
        s4bVar.e = gl.S1(0.8f, 1.2f, e9dVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (mb6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                s4b s4bVar = (s4b) arrayList.get(i);
                long j = s4bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - s4bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(s4bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                s4bVar.a = (s4bVar.c * min) + s4bVar.a;
                s4bVar.b = (s4bVar.d * min) + s4bVar.b;
                float f2 = 4.0f * f;
                s4bVar.h = f2 - (f * f2);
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
                    s4b s4bVar = (s4b) arrayList.get(i);
                    if (!this.c.contains((int) s4bVar.a, (int) s4bVar.b)) {
                        c(s4bVar, currentTimeMillis, this.k);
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
