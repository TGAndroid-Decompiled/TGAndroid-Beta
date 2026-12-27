package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class m2f {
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
    public final u2f n = new u2f((byte) 1);
    public final v2f o = new Object();
    public final u2f p = new u2f((byte) 0);
    public final x5b q = new x5b((byte) 8);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        u2f u2fVar = this.p;
        die dieVar = u2fVar.a;
        int round = Math.round(65535.0f * f);
        if (u2fVar.c == null || dieVar.c(bitmap) || round != u2fVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = u2fVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || u2fVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                u2fVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, u2fVar.c, f);
            dieVar.f(bitmap);
            u2fVar.b = round;
        }
        return u2fVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        x5b x5bVar = this.q;
        die dieVar = (die) x5bVar.b;
        if (((Bitmap) x5bVar.c) == null || dieVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) x5bVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) x5bVar.c).getHeight() != height) {
                x5bVar.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) x5bVar.c, 255);
            dieVar.f(bitmap);
        }
        return (Bitmap) x5bVar.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        u2f u2fVar = this.n;
        die dieVar = u2fVar.a;
        if (u2fVar.c == null || dieVar.c(bitmap) || i != u2fVar.b) {
            Bitmap bitmap2 = u2fVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || u2fVar.c.getHeight() != bitmap.getHeight()) {
                u2fVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, u2fVar.c, i);
            dieVar.f(bitmap);
            u2fVar.b = i;
        }
        return u2fVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        v2f v2fVar = this.o;
        if (!v2fVar.f || i != v2fVar.c || i2 != v2fVar.d) {
            if (v2fVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                v2fVar.a = Bitmap.createBitmap(1, 1, config);
                v2fVar.b = Bitmap.createBitmap(1, 1, config);
            }
            v2fVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(v2fVar.a, v2fVar.b, i2);
            v2fVar.e = v2fVar.b.getPixel(0, 0) | (-16777216);
            v2fVar.c = i;
            v2fVar.d = i2;
            v2fVar.f = true;
        }
        return v2fVar.e;
    }
}
