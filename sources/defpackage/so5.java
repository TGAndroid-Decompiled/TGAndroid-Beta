package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class so5 implements Runnable {
    public Thread a;
    public final Object b = new Object();
    public final ro5 c;
    public boolean d;
    public final dp5 e;

    public so5(dp5 dp5Var, ro5 ro5Var) {
        this.e = dp5Var;
        this.c = ro5Var;
    }

    public static Bitmap a(Bitmap bitmap, TLRPC.WallPaper wallPaper) {
        int p;
        int g;
        if (wallPaper.pattern && wallPaper.settings != null) {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            boolean z = true;
            if (wallPaperSettings.second_background_color == 0) {
                g = hm.U0(wallPaperSettings.background_color, false);
                canvas.drawColor(co2.p(wallPaper.settings.background_color, 255));
            } else {
                int i = wallPaperSettings.third_background_color;
                int i2 = wallPaperSettings.background_color;
                if (i == 0) {
                    int p2 = co2.p(i2, 255);
                    int p3 = co2.p(wallPaper.settings.second_background_color, 255);
                    int w0 = hm.w0(p2, p3);
                    GradientDrawable gradientDrawable = new GradientDrawable(ye0.c(wallPaper.settings.rotation), new int[]{p2, p3});
                    gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                    gradientDrawable.draw(canvas);
                    g = w0;
                } else {
                    int p4 = co2.p(i2, 255);
                    int p5 = co2.p(wallPaper.settings.second_background_color, 255);
                    int p6 = co2.p(wallPaper.settings.third_background_color, 255);
                    int i3 = wallPaper.settings.fourth_background_color;
                    if (i3 == 0) {
                        p = 0;
                    } else {
                        p = co2.p(i3, 255);
                    }
                    g = lj7.g(p4, p5, p6, p);
                    lj7 lj7Var = new lj7();
                    lj7Var.n(true, p4, p5, p6, p);
                    lj7Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                    lj7Var.r(wallPaper.settings.intensity, bitmap);
                    lj7Var.draw(canvas);
                    z = false;
                }
            }
            if (z) {
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(g, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((wallPaper.settings.intensity / 100.0f) * 255.0f));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            }
            return createBitmap;
        }
        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper.settings;
        if (wallPaperSettings2 != null && wallPaperSettings2.blur) {
            return Utilities.e(bitmap);
        }
        return bitmap;
    }

    public final void b(q49 q49Var, int i, int i2, boolean z, boolean z2) {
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
        q49Var.b();
        Bitmap createBitmap2 = Bitmap.createBitmap(q49Var.b, q49Var.c, config);
        if (z) {
            i3 = q49Var.e[0] - 1;
        } else {
            i3 = 0;
        }
        q49Var.D0 = i3;
        q49Var.a(createBitmap2);
        q49Var.c();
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
        q49Var.x(false);
        createBitmap2.recycle();
        c(bitmapDrawable);
    }

    public final void c(BitmapDrawable bitmapDrawable) {
        hm.c3(new hi5(this, bitmapDrawable, (byte) 8));
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so5.d():void");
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
