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
public final class qhb {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public sw6 l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public qhb(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new phb(this));
        }
        int M = cm.M(10.0f);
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
        paint.setColor(j6c.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            sw6 sw6Var = new sw6(i2);
            this.l = sw6Var;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < sw6Var.b; i5++) {
                sw6.d((float[]) sw6Var.d, i5, 0.0f, 0.0f, width, height);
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
        if (!fk6.e(131072)) {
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
                phb phbVar = (phb) arrayList.get(i3);
                float f3 = phbVar.i * phbVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                sw6 sw6Var = this.l;
                float f6 = phbVar.a;
                float f7 = phbVar.b;
                sw6.d((float[]) sw6Var.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.w(i3, lq2.o(i, (int) (Utilities.l(phbVar.h * f) * 255.0f)));
            }
            t4.c(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                phb phbVar2 = (phb) arrayList.get(i4);
                float f8 = phbVar2.h * f;
                qhb qhbVar = phbVar2.j;
                Paint paint = qhbVar.f;
                Rect rect = qhbVar.g;
                Bitmap bitmap2 = qhbVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) fr1.f((bitmap2.getWidth() / f2) * phbVar2.i, phbVar2.e, f8, phbVar2.a), (int) fr1.f((bitmap2.getHeight() / f2) * phbVar2.i, phbVar2.e, f8, phbVar2.b), (int) y40.y((bitmap2.getWidth() / f2) * phbVar2.i, phbVar2.e, f8, phbVar2.a), (int) y40.y((bitmap2.getHeight() / f9) * phbVar2.i, phbVar2.e, f8, phbVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(phb phbVar, long j, boolean z) {
        long j2;
        phbVar.f = j;
        dpd dpdVar = Utilities.c;
        phbVar.g = cm.X1(dpdVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            phbVar.f -= Utilities.l(dpdVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        phbVar.a = cm.U1(rectF.left, rectF.right, dpdVar.nextFloat());
        phbVar.b = cm.U1(rectF.top, rectF.bottom, dpdVar.nextFloat());
        if (this.a == 0) {
            phbVar.c = cm.M(cm.U1(-7.0f, -18.0f, dpdVar.nextFloat()));
            phbVar.d = cm.M(cm.U1(-2.0f, 2.0f, dpdVar.nextFloat()));
        } else {
            phbVar.c = rectF.centerX() - phbVar.a;
            phbVar.d = rectF.centerY() - phbVar.b;
            float f = phbVar.c;
            float f2 = phbVar.d;
            float M = cm.M(cm.U1(1.0f, 4.0f, dpdVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            phbVar.c *= M;
            phbVar.d *= M;
        }
        phbVar.i = cm.U1(0.4f, 1.0f, dpdVar.nextFloat());
        phbVar.e = cm.U1(0.8f, 1.2f, dpdVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (fk6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                phb phbVar = (phb) arrayList.get(i);
                long j = phbVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - phbVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(phbVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                phbVar.a = (phbVar.c * min) + phbVar.a;
                phbVar.b = (phbVar.d * min) + phbVar.b;
                float f2 = 4.0f * f;
                phbVar.h = f2 - (f * f2);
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
                    phb phbVar = (phb) arrayList.get(i);
                    if (!this.c.contains((int) phbVar.a, (int) phbVar.b)) {
                        c(phbVar, currentTimeMillis, this.k);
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
