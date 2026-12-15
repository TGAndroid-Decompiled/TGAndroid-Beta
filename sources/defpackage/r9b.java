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
public final class r9b {
    public final byte a;
    public final ArrayList b;
    public final Bitmap d;
    public int e;
    public int j;
    public ccc l;
    public final Paint m;
    public long n;
    public long o;
    public final RectF c = new RectF();
    public final Paint f = new Paint(3);
    public final Rect g = new Rect();
    public float h = 1.0f;
    public final float i = 1.0f;
    public boolean k = true;

    public r9b(int i, int i2) {
        this.a = i;
        this.j = i2;
        this.b = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            this.b.add(new q9b(this));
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
        paint.setColor(vxb.p1(0.75f, -1));
        canvas.drawPath(path, paint);
        if (Build.VERSION.SDK_INT >= 29) {
            ccc cccVar = new ccc(i2);
            this.l = cccVar;
            float width = createBitmap.getWidth();
            float height = createBitmap.getHeight();
            for (int i5 = 0; i5 < cccVar.b; i5++) {
                ccc.d((float[]) cccVar.d, i5, 0.0f, 0.0f, width, height);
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
        if (!we6.e(131072)) {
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
                q9b q9bVar = (q9b) arrayList.get(i3);
                float f3 = q9bVar.i * q9bVar.e * f;
                float f4 = (width / 2.0f) * f3;
                float f5 = (height / 2.0f) * f3;
                ccc cccVar = this.l;
                float f6 = q9bVar.a;
                float f7 = q9bVar.b;
                ccc.d((float[]) cccVar.c, i3, f6 - f4, f7 - f5, f6 + f4, f7 + f5);
                this.l.s(i3, hp2.o(i, (int) (Utilities.l(q9bVar.h * f) * 255.0f)));
            }
            t4.c(canvas, this.l, min, this.m);
        } else {
            if (this.e != i) {
                this.e = i;
                this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            int i4 = 0;
            while (i4 < min) {
                q9b q9bVar2 = (q9b) arrayList.get(i4);
                float f8 = q9bVar2.h * f;
                r9b r9bVar = q9bVar2.j;
                Paint paint = r9bVar.f;
                Rect rect = r9bVar.g;
                Bitmap bitmap2 = r9bVar.d;
                paint.setAlpha((int) (f8 * 255.0f));
                float f9 = f2;
                rect.set((int) ds1.i((bitmap2.getWidth() / f2) * q9bVar2.i, q9bVar2.e, f8, q9bVar2.a), (int) ds1.i((bitmap2.getHeight() / f2) * q9bVar2.i, q9bVar2.e, f8, q9bVar2.b), (int) o40.y((bitmap2.getWidth() / f2) * q9bVar2.i, q9bVar2.e, f8, q9bVar2.a), (int) o40.y((bitmap2.getHeight() / f9) * q9bVar2.i, q9bVar2.e, f8, q9bVar2.b));
                canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
                i4++;
                f2 = f9;
            }
        }
        this.k = false;
    }

    public final void c(q9b q9bVar, long j, boolean z) {
        long j2;
        q9bVar.f = j;
        fed fedVar = Utilities.c;
        q9bVar.g = bm.X1(fedVar.nextFloat(), 500, 2500) * this.i;
        if (z) {
            q9bVar.f -= Utilities.l(fedVar.nextFloat()) * ((float) j2);
        }
        RectF rectF = this.c;
        q9bVar.a = bm.U1(rectF.left, rectF.right, fedVar.nextFloat());
        q9bVar.b = bm.U1(rectF.top, rectF.bottom, fedVar.nextFloat());
        if (this.a == 0) {
            q9bVar.c = bm.M(bm.U1(-7.0f, -18.0f, fedVar.nextFloat()));
            q9bVar.d = bm.M(bm.U1(-2.0f, 2.0f, fedVar.nextFloat()));
        } else {
            q9bVar.c = rectF.centerX() - q9bVar.a;
            q9bVar.d = rectF.centerY() - q9bVar.b;
            float f = q9bVar.c;
            float f2 = q9bVar.d;
            float M = bm.M(bm.U1(1.0f, 4.0f, fedVar.nextFloat())) / ((float) Math.sqrt((f2 * f2) + (f * f)));
            q9bVar.c *= M;
            q9bVar.d *= M;
        }
        q9bVar.i = bm.U1(0.4f, 1.0f, fedVar.nextFloat());
        q9bVar.e = bm.U1(0.8f, 1.2f, fedVar.nextFloat()) * 0.7f;
    }

    public final boolean d() {
        float f;
        if (we6.e(131072)) {
            long currentTimeMillis = System.currentTimeMillis();
            float min = (((float) Math.min(this.o - currentTimeMillis, 16L)) / 1000.0f) * this.h;
            int i = 0;
            while (true) {
                int i2 = this.j;
                ArrayList arrayList = this.b;
                if (i >= Math.min(i2, arrayList.size())) {
                    break;
                }
                q9b q9bVar = (q9b) arrayList.get(i);
                long j = q9bVar.g;
                if (j <= 0) {
                    f = 2.0f;
                } else {
                    f = ((float) (currentTimeMillis - q9bVar.f)) / ((float) j);
                }
                if (f > 1.0f) {
                    c(q9bVar, currentTimeMillis, this.k);
                    f = 0.0f;
                }
                q9bVar.a = (q9bVar.c * min) + q9bVar.a;
                q9bVar.b = (q9bVar.d * min) + q9bVar.b;
                float f2 = 4.0f * f;
                q9bVar.h = f2 - (f * f2);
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
                    q9b q9bVar = (q9b) arrayList.get(i);
                    if (!this.c.contains((int) q9bVar.a, (int) q9bVar.b)) {
                        c(q9bVar, currentTimeMillis, this.k);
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
