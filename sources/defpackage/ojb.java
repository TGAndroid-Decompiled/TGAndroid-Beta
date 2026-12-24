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
public final class ojb {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public dy6 l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public ojb(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new njb(this));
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
        paint.setColor(l8c.q1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            dy6 dy6Var = new dy6(i2);
            this.l = dy6Var;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < dy6Var.b; i5++) {
                dy6.d(0.0f, 0.0f, width, height, i5, (float[]) dy6Var.d);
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
        if (!ol6.e(131072)) {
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
                njb njbVar = (njb) arrayList.get(i3);
                float f3 = njbVar.i * njbVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                dy6 dy6Var = this.l;
                float f6 = njbVar.a;
                float f7 = njbVar.b;
                dy6.d(f6 - f4, f7 - f5, f4 + f6, f5 + f7, i3, (float[]) dy6Var.c);
                this.l.w(i3, or2.p(i, (int) (Utilities.l(njbVar.h * f) * 255.0f)));
            }
            t4.b(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                njb njbVar2 = (njb) arrayList.get(i4);
                float f8 = njbVar2.h * f;
                ojb ojbVar = njbVar2.j;
                Paint paint = ojbVar.f;
                Rect rect = ojbVar.g;
                Bitmap bitmap2 = ojbVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) ds1.f((bitmap2.getWidth() / f2) * njbVar2.i, njbVar2.e, f8, njbVar2.a), (int) ds1.f((bitmap2.getHeight() / f2) * njbVar2.i, njbVar2.e, f8, njbVar2.b), (int) y50.y((bitmap2.getWidth() / f2) * njbVar2.i, njbVar2.e, f8, njbVar2.a), (int) y50.y((bitmap2.getHeight() / f9) * njbVar2.i, njbVar2.e, f8, njbVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, ojbVar.f);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(njb njbVar, long j, boolean z) {
        long j2;
        njbVar.f = j;
        srd srdVar = Utilities.c;
        njbVar.g = cn.Y1(srdVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            njbVar.f -= Utilities.l(srdVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        njbVar.a = cn.V1(rectF.left, rectF.right, srdVar.nextFloat());
        njbVar.b = cn.V1(rectF.top, rectF.bottom, srdVar.nextFloat());
        if (this.a == 0) {
            njbVar.c = cn.M(cn.V1(-7.0f, -18.0f, srdVar.nextFloat()));
            njbVar.d = cn.M(cn.V1(-2.0f, 2.0f, srdVar.nextFloat()));
        } else {
            njbVar.c = rectF.centerX() - njbVar.a;
            njbVar.d = rectF.centerY() - njbVar.b;
            float f = njbVar.c;
            float f2 = njbVar.d;
            float M = cn.M(cn.V1(1.0f, 4.0f, srdVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            njbVar.c *= M;
            njbVar.d *= M;
        }
        njbVar.i = cn.V1(0.4f, 1.0f, srdVar.nextFloat());
        njbVar.e = cn.V1(0.8f, 1.2f, srdVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (ol6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                njb njbVar = (njb) arrayList.get(i);
                long j = njbVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - njbVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(njbVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                njbVar.a = (njbVar.c * min) + njbVar.a;
                njbVar.b = (njbVar.d * min) + njbVar.b;
                float f2 = 4.0f * f;
                njbVar.h = f2 - (f * f2);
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
                    njb njbVar = (njb) arrayList.get(i);
                    if (!this.c.contains((int) njbVar.a, (int) njbVar.b)) {
                        c(njbVar, currentTimeMillis, this.k);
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
