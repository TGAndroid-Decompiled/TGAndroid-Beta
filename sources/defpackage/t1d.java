package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class t1d {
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
    public final b2d n = new b2d((byte) 1);
    public final c2d o = new Object();
    public final b2d p = new b2d((byte) 0);
    public final jpb q = new jpb((byte) 4);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        b2d b2dVar = this.p;
        djc djcVar = b2dVar.a;
        int round = Math.round(65535.0f * f);
        if (b2dVar.c == null || djcVar.c(bitmap) || round != b2dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = b2dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || b2dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                b2dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, b2dVar.c, f);
            djcVar.f(bitmap);
            b2dVar.b = round;
        }
        return b2dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        jpb jpbVar = this.q;
        djc djcVar = (djc) jpbVar.b;
        if (((Bitmap) jpbVar.c) == null || djcVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) jpbVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) jpbVar.c).getHeight() != height) {
                jpbVar.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) jpbVar.c, 255);
            djcVar.f(bitmap);
        }
        return (Bitmap) jpbVar.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        b2d b2dVar = this.n;
        djc djcVar = b2dVar.a;
        if (b2dVar.c == null || djcVar.c(bitmap) || i != b2dVar.b) {
            Bitmap bitmap2 = b2dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || b2dVar.c.getHeight() != bitmap.getHeight()) {
                b2dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, b2dVar.c, i);
            djcVar.f(bitmap);
            b2dVar.b = i;
        }
        return b2dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        c2d c2dVar = this.o;
        if (!c2dVar.f || i != c2dVar.c || i2 != c2dVar.d) {
            if (c2dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                c2dVar.a = Bitmap.createBitmap(1, 1, config);
                c2dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            c2dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(c2dVar.a, c2dVar.b, i2);
            c2dVar.e = c2dVar.b.getPixel(0, 0) | (-16777216);
            c2dVar.c = i;
            c2dVar.d = i2;
            c2dVar.f = true;
        }
        return c2dVar.e;
    }
}
