package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class u5d {
    public float f;
    public float g;
    public Bitmap h;
    public boolean i;
    public int j;
    public Bitmap k;
    public int l;
    public float m;
    public int a = 255;
    public final RectF b = new RectF();
    public final Matrix c = new Matrix();
    public final Matrix d = new Matrix();
    public float e = 1.0f;
    public final c6d n = new c6d((byte) 1);
    public final d6d o = new Object();
    public final c6d p = new c6d((byte) 0);
    public final jgc q = new jgc((byte) 5);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        c6d c6dVar = this.p;
        dnc dncVar = c6dVar.a;
        int round = Math.round(65535.0f * f);
        if (c6dVar.c == null || dncVar.c(bitmap) || round != c6dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = c6dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || c6dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                c6dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, c6dVar.c, f);
            dncVar.f(bitmap);
            c6dVar.b = round;
        }
        return c6dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        jgc jgcVar = this.q;
        dnc dncVar = (dnc) jgcVar.b;
        if (((Bitmap) jgcVar.c) == null || dncVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) jgcVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) jgcVar.c).getHeight() != height) {
                jgcVar.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) jgcVar.c, 255);
            dncVar.f(bitmap);
        }
        return (Bitmap) jgcVar.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        c6d c6dVar = this.n;
        dnc dncVar = c6dVar.a;
        if (c6dVar.c == null || dncVar.c(bitmap) || i != c6dVar.b) {
            Bitmap bitmap2 = c6dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || c6dVar.c.getHeight() != bitmap.getHeight()) {
                c6dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, c6dVar.c, i);
            dncVar.f(bitmap);
            c6dVar.b = i;
        }
        return c6dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        d6d d6dVar = this.o;
        if (!d6dVar.f || i != d6dVar.c || i2 != d6dVar.d) {
            if (d6dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                d6dVar.a = Bitmap.createBitmap(1, 1, config);
                d6dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            d6dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(d6dVar.a, d6dVar.b, i2);
            d6dVar.e = d6dVar.b.getPixel(0, 0) | (-16777216);
            d6dVar.c = i;
            d6dVar.d = i2;
            d6dVar.f = true;
        }
        return d6dVar.e;
    }
}
