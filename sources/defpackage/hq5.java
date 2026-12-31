package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;
public final class hq5 implements Runnable {
    public Thread a;
    public final Object b = new Object();
    public final gq5 c;
    public boolean d;
    public final sq5 e;

    public hq5(sq5 sq5Var, gq5 gq5Var) {
        this.e = sq5Var;
        this.c = gq5Var;
    }

    public static Bitmap a(Bitmap bitmap, ibd ibdVar) {
        int p;
        int i;
        if (ibdVar.pattern && ibdVar.settings != null) {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            jbd jbdVar = ibdVar.settings;
            boolean z = true;
            if (jbdVar.second_background_color == 0) {
                i = pm.X0(jbdVar.background_color, false);
                canvas.drawColor(en2.p(ibdVar.settings.background_color, 255));
            } else {
                int i2 = jbdVar.third_background_color;
                int i3 = jbdVar.background_color;
                if (i2 == 0) {
                    int p2 = en2.p(i3, 255);
                    int p3 = en2.p(ibdVar.settings.second_background_color, 255);
                    int y0 = pm.y0(p2, p3);
                    GradientDrawable gradientDrawable = new GradientDrawable(qf0.c(ibdVar.settings.rotation), new int[]{p2, p3});
                    gradientDrawable.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                    gradientDrawable.draw(canvas);
                    i = y0;
                } else {
                    int p4 = en2.p(i3, 255);
                    int p5 = en2.p(ibdVar.settings.second_background_color, 255);
                    int p6 = en2.p(ibdVar.settings.third_background_color, 255);
                    int i4 = ibdVar.settings.fourth_background_color;
                    if (i4 == 0) {
                        p = 0;
                    } else {
                        p = en2.p(i4, 255);
                    }
                    if (vk7.j(p4, p5, p6, p)) {
                        i = -1;
                    } else {
                        i = -16777216;
                    }
                    vk7 vk7Var = new vk7();
                    vk7Var.q(true, p4, p5, p6, p);
                    vk7Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
                    vk7Var.v(ibdVar.settings.intensity, bitmap);
                    vk7Var.draw(canvas);
                    z = false;
                }
            }
            if (z) {
                Paint paint = new Paint(2);
                paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                paint.setAlpha((int) ((ibdVar.settings.intensity / 100.0f) * 255.0f));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            }
            return createBitmap;
        }
        jbd jbdVar2 = ibdVar.settings;
        if (jbdVar2 != null && jbdVar2.blur) {
            return Utilities.e(bitmap);
        }
        return bitmap;
    }

    public final void b(a79 a79Var, int i, int i2, boolean z, boolean z2) {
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
        a79Var.b();
        Bitmap createBitmap2 = Bitmap.createBitmap(a79Var.b, a79Var.c, config);
        if (z) {
            i3 = a79Var.e[0] - 1;
        } else {
            i3 = 0;
        }
        a79Var.E0 = i3;
        a79Var.a(createBitmap2);
        a79Var.c();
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
        a79Var.y(false);
        createBitmap2.recycle();
        c(bitmapDrawable);
    }

    public final void c(BitmapDrawable bitmapDrawable) {
        pm.h3(new b85(this, bitmapDrawable, (byte) 20));
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq5.d():void");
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
