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
public final class pib {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public rlc l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public pib(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new oib(this));
        }
        int M = cn.M(10.0f);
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
        paint.setColor(d7c.q1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            rlc rlcVar = new rlc(i2);
            this.l = rlcVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < rlcVar.b; i5++) {
                rlc.d(0.0f, 0.0f, width, height, i5, (float[]) rlcVar.d);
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
        if (!ml6.e(131072)) {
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
                oib oibVar = (oib) arrayList.get(i3);
                float f3 = oibVar.i * oibVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                rlc rlcVar = this.l;
                float f6 = oibVar.a;
                float f7 = oibVar.b;
                rlc.d(f6 - f4, f7 - f5, f4 + f6, f5 + f7, i3, (float[]) rlcVar.c);
                this.l.t(i3, mr2.p(i, (int) (Utilities.l(oibVar.h * f) * 255.0f)));
            }
            t4.b(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                oib oibVar2 = (oib) arrayList.get(i4);
                float f8 = oibVar2.h * f;
                pib pibVar = oibVar2.j;
                Paint paint = pibVar.f;
                Rect rect = pibVar.g;
                Bitmap bitmap2 = pibVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) bs1.f((bitmap2.getWidth() / f2) * oibVar2.i, oibVar2.e, f8, oibVar2.a), (int) bs1.f((bitmap2.getHeight() / f2) * oibVar2.i, oibVar2.e, f8, oibVar2.b), (int) y50.y((bitmap2.getWidth() / f2) * oibVar2.i, oibVar2.e, f8, oibVar2.a), (int) y50.y((bitmap2.getHeight() / f9) * oibVar2.i, oibVar2.e, f8, oibVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, pibVar.f);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(oib oibVar, long j, boolean z) {
        long j2;
        oibVar.f = j;
        jqd jqdVar = Utilities.c;
        oibVar.g = cn.Y1(jqdVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            oibVar.f -= Utilities.l(jqdVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        oibVar.a = cn.V1(rectF.left, rectF.right, jqdVar.nextFloat());
        oibVar.b = cn.V1(rectF.top, rectF.bottom, jqdVar.nextFloat());
        if (this.a == 0) {
            oibVar.c = cn.M(cn.V1(-7.0f, -18.0f, jqdVar.nextFloat()));
            oibVar.d = cn.M(cn.V1(-2.0f, 2.0f, jqdVar.nextFloat()));
        } else {
            oibVar.c = rectF.centerX() - oibVar.a;
            oibVar.d = rectF.centerY() - oibVar.b;
            float f = oibVar.c;
            float f2 = oibVar.d;
            float M = cn.M(cn.V1(1.0f, 4.0f, jqdVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            oibVar.c *= M;
            oibVar.d *= M;
        }
        oibVar.i = cn.V1(0.4f, 1.0f, jqdVar.nextFloat());
        oibVar.e = cn.V1(0.8f, 1.2f, jqdVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (ml6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                oib oibVar = (oib) arrayList.get(i);
                long j = oibVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - oibVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(oibVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                oibVar.a = (oibVar.c * min) + oibVar.a;
                oibVar.b = (oibVar.d * min) + oibVar.b;
                float f2 = 4.0f * f;
                oibVar.h = f2 - (f * f2);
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
                    oib oibVar = (oib) arrayList.get(i);
                    if (!this.c.contains((int) oibVar.a, (int) oibVar.b)) {
                        c(oibVar, currentTimeMillis, this.k);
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
