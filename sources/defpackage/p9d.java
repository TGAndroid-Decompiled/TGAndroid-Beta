package defpackage;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
public final class p9d {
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
    public final x9d n = new x9d((byte) 1);
    public final y9d o = new Object();
    public final x9d p = new x9d((byte) 0);
    public final awb q = new awb((byte) 4);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        x9d x9dVar = this.p;
        pqc pqcVar = x9dVar.a;
        int round = Math.round(65535.0f * f);
        if (x9dVar.c == null || pqcVar.c(bitmap) || round != x9dVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = x9dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || x9dVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                x9dVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, x9dVar.c, f);
            pqcVar.f(bitmap);
            x9dVar.b = round;
        }
        return x9dVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        awb awbVar = this.q;
        pqc pqcVar = (pqc) awbVar.b;
        if (((Bitmap) awbVar.c) == null || pqcVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) awbVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) awbVar.c).getHeight() != height) {
                awbVar.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) awbVar.c, 255);
            pqcVar.f(bitmap);
        }
        return (Bitmap) awbVar.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        x9d x9dVar = this.n;
        pqc pqcVar = x9dVar.a;
        if (x9dVar.c == null || pqcVar.c(bitmap) || i != x9dVar.b) {
            Bitmap bitmap2 = x9dVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || x9dVar.c.getHeight() != bitmap.getHeight()) {
                x9dVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, x9dVar.c, i);
            pqcVar.f(bitmap);
            x9dVar.b = i;
        }
        return x9dVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        y9d y9dVar = this.o;
        if (!y9dVar.f || i != y9dVar.c || i2 != y9dVar.d) {
            if (y9dVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                y9dVar.a = Bitmap.createBitmap(1, 1, config);
                y9dVar.b = Bitmap.createBitmap(1, 1, config);
            }
            y9dVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(y9dVar.a, y9dVar.b, i2);
            y9dVar.e = y9dVar.b.getPixel(0, 0) | (-16777216);
            y9dVar.c = i;
            y9dVar.d = i2;
            y9dVar.f = true;
        }
        return y9dVar.e;
    }
}
