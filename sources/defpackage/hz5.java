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
public final class hz5 implements Runnable {
    public Thread a;
    public final Object b = new Object();
    public final gz5 c;
    public boolean d;
    public final sz5 e;

    public hz5(sz5 sz5Var, gz5 gz5Var) {
        this.e = sz5Var;
        this.c = gz5Var;
    }

    public static Bitmap a(Bitmap bitmap, TLRPC.WallPaper wallPaper) {
        int p;
        int i;
        if (wallPaper.pattern && wallPaper.settings != null) {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
            boolean z = true;
            if (wallPaperSettings.second_background_color == 0) {
                i = cn.X0(wallPaperSettings.background_color, false);
                canvas.drawColor(mr2.p(wallPaper.settings.background_color, 255));
            } else {
                int i2 = wallPaperSettings.third_background_color;
                int i3 = wallPaperSettings.background_color;
                if (i2 == 0) {
                    int p2 = mr2.p(i3, 255);
                    int p3 = mr2.p(wallPaper.settings.second_background_color, 255);
                    int y0 = cn.y0(p2, p3);
                    GradientDrawable gradientDrawable = new GradientDrawable(sg0.c(wallPaper.settings.rotation), new int[]{p2, p3});
                    gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                    gradientDrawable.draw(canvas);
                    i = y0;
                } else {
                    int p4 = mr2.p(i3, 255);
                    int p5 = mr2.p(wallPaper.settings.second_background_color, 255);
                    int p6 = mr2.p(wallPaper.settings.third_background_color, 255);
                    int i4 = wallPaper.settings.fourth_background_color;
                    if (i4 == 0) {
                        p = 0;
                    } else {
                        p = mr2.p(i4, 255);
                    }
                    if (pu7.j(p4, p5, p6, p)) {
                        i = -1;
                    } else {
                        i = -16777216;
                    }
                    pu7 pu7Var = new pu7();
                    pu7Var.q(true, p4, p5, p6, p);
                    pu7Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                    pu7Var.v(wallPaper.settings.intensity, bitmap);
                    pu7Var.draw(canvas);
                    z = false;
                }
            }
            if (z) {
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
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

    public final void b(vi9 vi9Var, int i, int i2, boolean z, boolean z2) {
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
        vi9Var.b();
        Bitmap createBitmap2 = Bitmap.createBitmap(vi9Var.b, vi9Var.c, config);
        if (z) {
            i3 = vi9Var.e[0] - 1;
        } else {
            i3 = 0;
        }
        vi9Var.E0 = i3;
        vi9Var.a(createBitmap2);
        vi9Var.c();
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
        vi9Var.y(false);
        createBitmap2.recycle();
        c(bitmapDrawable);
    }

    public final void c(BitmapDrawable bitmapDrawable) {
        cn.g3(new af5(this, bitmapDrawable, (byte) 20));
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz5.d():void");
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
