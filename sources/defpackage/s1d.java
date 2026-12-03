package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class s1d {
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
    public final a2d n = new a2d((byte) 1);
    public final b2d o = new Object();
    public final a2d p = new a2d((byte) 0);
    public final ipb q = new ipb((byte) 4);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        a2d a2dVar = this.p;
        cjc cjcVar = a2dVar.a;
        int round = Math.round(65535.0f * f);
        if (a2dVar.c == null || cjcVar.c(bitmap) || round != a2dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = a2dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || a2dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                a2dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, a2dVar.c, f);
            cjcVar.f(bitmap);
            a2dVar.b = round;
        }
        return a2dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        ipb ipbVar = this.q;
        cjc cjcVar = (cjc) ipbVar.b;
        if (((Bitmap) ipbVar.c) == null || cjcVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) ipbVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) ipbVar.c).getHeight() != height) {
                ipbVar.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) ipbVar.c, 255);
            cjcVar.f(bitmap);
        }
        return (Bitmap) ipbVar.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        a2d a2dVar = this.n;
        cjc cjcVar = a2dVar.a;
        if (a2dVar.c == null || cjcVar.c(bitmap) || i != a2dVar.b) {
            Bitmap bitmap2 = a2dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || a2dVar.c.getHeight() != bitmap.getHeight()) {
                a2dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, a2dVar.c, i);
            cjcVar.f(bitmap);
            a2dVar.b = i;
        }
        return a2dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        b2d b2dVar = this.o;
        if (!b2dVar.f || i != b2dVar.c || i2 != b2dVar.d) {
            if (b2dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                b2dVar.a = Bitmap.createBitmap(1, 1, config);
                b2dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            b2dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(b2dVar.a, b2dVar.b, i2);
            b2dVar.e = b2dVar.b.getPixel(0, 0) | (-16777216);
            b2dVar.c = i;
            b2dVar.d = i2;
            b2dVar.f = true;
        }
        return b2dVar.e;
    }
}
