package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class ot5 implements Runnable {
    public Thread a;
    public final Object b = new Object();
    public final nt5 c;
    public boolean d;
    public final zt5 e;

    public ot5(zt5 zt5Var, nt5 nt5Var) {
        this.e = zt5Var;
        this.c = nt5Var;
    }

    public static Bitmap a(Bitmap bitmap, m4d m4dVar) {
        int p;
        int i;
        if (m4dVar.pattern && m4dVar.settings != null) {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            n4d n4dVar = m4dVar.settings;
            boolean z = true;
            if (n4dVar.second_background_color == 0) {
                i = nm.X0(n4dVar.background_color, false);
                canvas.drawColor(so2.p(m4dVar.settings.background_color, 255));
            } else {
                int i2 = n4dVar.third_background_color;
                int i3 = n4dVar.background_color;
                if (i2 == 0) {
                    int p2 = so2.p(i3, 255);
                    int p3 = so2.p(m4dVar.settings.second_background_color, 255);
                    int y0 = nm.y0(p2, p3);
                    GradientDrawable gradientDrawable = new GradientDrawable(wf0.c(m4dVar.settings.rotation), new int[]{p2, p3});
                    gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                    gradientDrawable.draw(canvas);
                    i = y0;
                } else {
                    int p4 = so2.p(i3, 255);
                    int p5 = so2.p(m4dVar.settings.second_background_color, 255);
                    int p6 = so2.p(m4dVar.settings.third_background_color, 255);
                    int i4 = m4dVar.settings.fourth_background_color;
                    if (i4 == 0) {
                        p = 0;
                    } else {
                        p = so2.p(i4, 255);
                    }
                    if (bp7.j(p4, p5, p6, p)) {
                        i = -1;
                    } else {
                        i = -16777216;
                    }
                    bp7 bp7Var = new bp7();
                    bp7Var.q(true, p4, p5, p6, p);
                    bp7Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                    bp7Var.v(m4dVar.settings.intensity, bitmap);
                    bp7Var.draw(canvas);
                    z = false;
                }
            }
            if (z) {
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((m4dVar.settings.intensity / 100.0f) * 255.0f));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            }
            return createBitmap;
        }
        n4d n4dVar2 = m4dVar.settings;
        if (n4dVar2 != null && n4dVar2.blur) {
            return Utilities.e(bitmap);
        }
        return bitmap;
    }

    public final void b(ic9 ic9Var, int i, int i2, boolean z, boolean z2) {
        Bitmap.Config config;
        Bitmap createBitmap;
        Canvas canvas;
        int i3;
        BitmapDrawable bitmapDrawable;
        if (z && z2) {
            float f = i * 1.2f;
            float f2 = i2 * 1.2f;
            config = Bitmap.Config.ARGB_8888;
            createBitmap = Bitmap.createBitmap((int) f, (int) f2, config);
            canvas = new Canvas(createBitmap);
            canvas.scale(2.0f, 2.0f, f / 2.0f, f2 / 2.0f);
        } else {
            config = Bitmap.Config.ARGB_8888;
            createBitmap = Bitmap.createBitmap(i, i2, config);
            canvas = new Canvas(createBitmap);
        }
        ic9Var.b();
        Bitmap createBitmap2 = Bitmap.createBitmap(ic9Var.b, ic9Var.c, config);
        if (z) {
            i3 = ic9Var.e[0] - 1;
        } else {
            i3 = 0;
        }
        ic9Var.E0 = i3;
        ic9Var.a(createBitmap2);
        ic9Var.c();
        canvas.save();
        if (!z || !z2) {
            canvas.scale(createBitmap2.getWidth() / i, createBitmap2.getHeight() / i2, i / 2.0f, i2 / 2.0f);
        }
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        if (z && z2) {
            canvas.drawBitmap(createBitmap2, (createBitmap.getWidth() - createBitmap2.getWidth()) / 2.0f, (createBitmap.getHeight() - createBitmap2.getHeight()) / 2.0f, paint);
            bitmapDrawable = new BitmapDrawable(createBitmap);
        } else {
            canvas.drawBitmap(createBitmap2, 0.0f, 0.0f, paint);
            bitmapDrawable = new BitmapDrawable(createBitmap);
        }
        ic9Var.y(false);
        createBitmap2.recycle();
        c(bitmapDrawable);
    }

    public final void c(BitmapDrawable bitmapDrawable) {
        nm.h3(new va5(this, bitmapDrawable, (byte) 20));
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ot5.d():void");
    }

    @Override
    public final void run() {
        try {
            d();
            synchronized (this.b) {
                this.a = null;
            }
            Thread.interrupted();
        } catch (Throwable th) {
            synchronized (this.b) {
                this.a = null;
                Thread.interrupted();
                throw th;
            }
        }
    }
}
